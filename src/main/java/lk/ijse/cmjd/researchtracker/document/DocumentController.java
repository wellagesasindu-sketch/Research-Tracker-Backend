package lk.ijse.cmjd.researchtracker.document;

import lk.ijse.cmjd.researchtracker.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @GetMapping("/api/projects/{id}/documents")
    public List<Document> list(@PathVariable String id) {
        return documentService.listByProject(id);
    }

    @PostMapping("/api/projects/{id}/documents")
    public Document upload(@PathVariable String id,
                           @RequestBody Document doc,
                           @AuthenticationPrincipal User currentUser) {
        return documentService.upload(id, doc, currentUser);
    }

    @DeleteMapping("/api/documents/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id,
                                       @AuthenticationPrincipal User currentUser) {
        documentService.delete(id, currentUser);
        return ResponseEntity.noContent().build();
    }
}
