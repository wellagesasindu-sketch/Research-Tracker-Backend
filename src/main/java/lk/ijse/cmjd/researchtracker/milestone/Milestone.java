package lk.ijse.cmjd.researchtracker.milestone;

import jakarta.persistence.*;
import lk.ijse.cmjd.researchtracker.common.BaseEntity;
import lk.ijse.cmjd.researchtracker.project.Project;
import lk.ijse.cmjd.researchtracker.user.User;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Milestone extends BaseEntity {

    @Id
    private String id;

    @ManyToOne(optional = false)
    private Project project;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    private LocalDate dueDate;

    private boolean isCompleted;

    @ManyToOne(optional = false)
    private User createdBy;

    @PrePersist
    public void onCreate() {
        if (id == null) id = UUID.randomUUID().toString();
        super.prePersist();
    }
}
