package com.example.health_monitor.alert;

import com.example.health_monitor.alert_user.AlertUserEntity;
import com.example.health_monitor.bio_data.BioDataEntity;
import com.example.health_monitor.bio_data.domain.Status;
import com.example.health_monitor.common.entity.BaseTimeEntity;
import com.example.health_monitor.room.RoomEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="alert_t")
@Getter
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AlertEntity extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idx;
    @Column(nullable = false)
    private String content;

    @OneToMany(mappedBy = "alert", cascade = { CascadeType.MERGE,CascadeType.PERSIST }, orphanRemoval = true)
    @ToString.Exclude
    private List<AlertUserEntity> alertUsers = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bio_data_id")
    private BioDataEntity bioData;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    private RoomEntity room;

    @Builder
    public AlertEntity(String content, BioDataEntity bioData, RoomEntity room) {
        this.content = content;
        this.bioData = bioData;
        this.room = room;
    }
}
