package lk.ijse.cmjd.researchtracker.document;

import lk.ijse.cmjd.researchtracker.exception.ResourceNotFoundException;
import lk.ijse.cmjd.researchtracker.exception.UnauthorizedException;
import lk.ijse.cmjd.researchtracker.project.Project;
import lk.ijse.cmjd.researchtracker.project.ProjectRepository;
import lk.ijse.cmjd.researchtracker.user.User;
import lk.ijse.cmjd.researchtracker.user.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final ProjectRepository projectRepository;

    public List<Document> listByProject(String projectId) {
        return documentRepository.findByProject_Id(projectId);
    }

    public Document upload(String projectId, Document doc, User currentUser) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (currentUser.getRole() == UserRole.VIEWER) {
            throw new UnauthorizedException("VIEWER cannot upload documents");
        }

        doc.setId(UUID.randomUUID().toString());
        doc.setProject(project);
        doc.setUploadedBy(currentUser);
        doc.setUploadedAt(LocalDateTime.now());
        return documentRepository.save(doc);
    }

    public void delete(String id, User currentUser) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found"));

        boolean isAdmin = currentUser.getRole() == UserRole.ADMIN;
        boolean isPiOfProject = doc.getProject().getPi().getId().equals(currentUser.getId())
                && currentUser.getRole() == UserRole.PI;
        if (!isAdmin && !isPiOfProject) {
            throw new UnauthorizedException("Only ADMIN or PI can delete document");
        }
        documentRepository.delete(doc);
    }
}
