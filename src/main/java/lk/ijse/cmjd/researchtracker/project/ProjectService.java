package lk.ijse.cmjd.researchtracker.project;

import lk.ijse.cmjd.researchtracker.exception.ResourceNotFoundException;
import lk.ijse.cmjd.researchtracker.exception.UnauthorizedException;
import lk.ijse.cmjd.researchtracker.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public List<Project> getAll() {
        return projectRepository.findAll();
    }

    public Project getById(String id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
    }

    public Project create(Project project, String piId, User currentUser) {
        if (!(currentUser.getRole() == UserRole.ADMIN || currentUser.getRole() == UserRole.PI)) {
            throw new UnauthorizedException("Only ADMIN or PI can create projects");
        }

        User pi = userRepository.findById(piId)
                .orElseThrow(() -> new ResourceNotFoundException("PI not found"));
        project.setPi(pi);
        project.setId(UUID.randomUUID().toString());
        if (project.getStatus() == null) {
            project.setStatus(ProjectStatus.PLANNING);
        }
        return projectRepository.save(project);
    }

    public Project update(String id, Project updated, User currentUser) {
        Project existing = getById(id);
        validateProjectOwnershipOrAdmin(existing, currentUser);

        existing.setTitle(updated.getTitle());
        existing.setSummary(updated.getSummary());
        existing.setTags(updated.getTags());
        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus());
        }
        return projectRepository.save(existing);
    }

    public Project updateStatus(String id, ProjectStatus status, User currentUser) {
        Project project = getById(id);
        validateProjectOwnershipOrAdmin(project, currentUser);
        project.setStatus(status);
        return projectRepository.save(project);
    }

    public void delete(String id, User currentUser) {
        if (currentUser.getRole() != UserRole.ADMIN) {
            throw new UnauthorizedException("Only ADMIN can delete projects");
        }
        projectRepository.deleteById(id);
    }

    private void validateProjectOwnershipOrAdmin(Project project, User user) {
        if (user.getRole() == UserRole.ADMIN) return;
        if (user.getRole() == UserRole.PI && project.getPi().getId().equals(user.getId())) return;
        throw new UnauthorizedException("Not allowed to modify this project");
    }
}
