package lk.ijse.cmjd.researchtracker.milestone;

import lk.ijse.cmjd.researchtracker.exception.ResourceNotFoundException;
import lk.ijse.cmjd.researchtracker.exception.UnauthorizedException;
import lk.ijse.cmjd.researchtracker.project.Project;
import lk.ijse.cmjd.researchtracker.project.ProjectRepository;
import lk.ijse.cmjd.researchtracker.user.User;
import lk.ijse.cmjd.researchtracker.user.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MilestoneService {

    private final MilestoneRepository milestoneRepository;
    private final ProjectRepository projectRepository;

    public List<Milestone> getByProject(String projectId) {
        return milestoneRepository.findByProject_Id(projectId);
    }

    public Milestone add(String projectId, Milestone m, User currentUser) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (currentUser.getRole() == UserRole.VIEWER) {
            throw new UnauthorizedException("VIEWER cannot create milestones");
        }

        m.setId(UUID.randomUUID().toString());
        m.setProject(project);
        m.setCreatedBy(currentUser);
        return milestoneRepository.save(m);
    }

    public Milestone update(String id, Milestone updated, User currentUser) {
        Milestone existing = milestoneRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Milestone not found"));

        if (currentUser.getRole() == UserRole.VIEWER) {
            throw new UnauthorizedException("VIEWER cannot update milestones");
        }

        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setDueDate(updated.getDueDate());
        existing.setCompleted(updated.isCompleted());
        return milestoneRepository.save(existing);
    }

    public void delete(String id, User currentUser) {
        if (currentUser.getRole() == UserRole.VIEWER) {
            throw new UnauthorizedException("VIEWER cannot delete milestones");
        }
        milestoneRepository.deleteById(id);
    }
}
