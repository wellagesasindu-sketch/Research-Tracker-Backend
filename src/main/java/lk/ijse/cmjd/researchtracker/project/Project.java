package lk.ijse.cmjd.researchtracker.project;

import jakarta.persistence.*;
import lk.ijse.cmjd.researchtracker.common.BaseEntity;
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
public class Project extends BaseEntity {

    @Id
    private String id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String summary;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status;

    @ManyToOne(optional = false)
    private User pi;

    private String tags;

    private LocalDate startDate;
    private LocalDate endDate;

    @PrePersist
    public void onCreate() {
        if (id == null) id = UUID.randomUUID().toString();
        if (status == null) status = ProjectStatus.PLANNING;
        super.prePersist();
    }

    @PreUpdate
    public void onUpdate() {
        super.preUpdate();
    }
}
