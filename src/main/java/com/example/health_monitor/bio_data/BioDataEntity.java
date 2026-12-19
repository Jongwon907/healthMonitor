package com.example.health_monitor.bio_data;

import com.example.health_monitor.alert.AlertEntity;
import com.example.health_monitor.bio_data.domain.Status;
import com.example.health_monitor.user.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="bio_data_t")
@Getter
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BioDataEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idx;
    @Column(nullable = false)
    private Integer heartRate;
    @Column(nullable = false)
    private Integer activity;
    @Column(nullable = false)
    private Integer oxygenSaturation;
    @Column
    private Integer totalSleep;
    @Enumerated(value = EnumType.STRING)
    @Setter
    private Status status;

    @OneToMany(mappedBy = "bioData", cascade = { CascadeType.MERGE, CascadeType.PERSIST })
    @ToString.Exclude
    private List<AlertEntity> alerts = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @Setter
    private UserEntity user;

    @Column(updatable = false)
    @CreatedDate
    private LocalDateTime createdAt;

    @Builder
    public BioDataEntity(Integer oxygenSaturation, Integer activity, Integer heartRate, Integer totalSleep , UserEntity user) {
        this.oxygenSaturation = oxygenSaturation;
        this.activity = activity;
        this.heartRate = heartRate;
        this.user = user;
        this.totalSleep = totalSleep;
    }
}
