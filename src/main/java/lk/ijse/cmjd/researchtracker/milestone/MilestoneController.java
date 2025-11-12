package lk.ijse.cmjd.researchtracker.milestone;

import lk.ijse.cmjd.researchtracker.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MilestoneController {

    private final MilestoneService milestoneService;

    @GetMapping("/api/projects/{id}/milestones")
    public List<Milestone> list(@PathVariable String id) {
        return milestoneService.getByProject(id);
    }

    @PostMapping("/api/projects/{id}/milestones")
    public Milestone add(@PathVariable String id,
                         @RequestBody Milestone milestone,
                         @AuthenticationPrincipal User currentUser) {
        return milestoneService.add(id, milestone, currentUser);
    }

    @PutMapping("/api/milestones/{id}")
    public Milestone update(@PathVariable String id,
                            @RequestBody Milestone milestone,
                            @AuthenticationPrincipal User currentUser) {
        return milestoneService.update(id, milestone, currentUser);
    }

    @DeleteMapping("/api/milestones/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id,
                                       @AuthenticationPrincipal User currentUser) {
        milestoneService.delete(id, currentUser);
        return ResponseEntity.noContent().build();
    }
}
