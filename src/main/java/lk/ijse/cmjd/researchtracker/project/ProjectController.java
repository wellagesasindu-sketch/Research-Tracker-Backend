package lk.ijse.cmjd.researchtracker.project;

import lk.ijse.cmjd.researchtracker.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public List<Project> all() {
        return projectService.getAll();
    }

    @GetMapping("/{id}")
    public Project byId(@PathVariable String id) {
        return projectService.getById(id);
    }

    @PostMapping
    public Project create(@RequestBody Project project,
                          @RequestParam String piId,
                          @AuthenticationPrincipal User currentUser) {
        return projectService.create(project, piId, currentUser);
    }

    @PutMapping("/{id}")
    public Project update(@PathVariable String id,
                          @RequestBody Project project,
                          @AuthenticationPrincipal User currentUser) {
        return projectService.update(id, project, currentUser);
    }

    @PatchMapping("/{id}/status")
    public Project updateStatus(@PathVariable String id,
                                @RequestParam ProjectStatus status,
                                @AuthenticationPrincipal User currentUser) {
        return projectService.updateStatus(id, status, currentUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id,
                                       @AuthenticationPrincipal User currentUser) {
        projectService.delete(id, currentUser);
        return ResponseEntity.noContent().build();
    }
}
