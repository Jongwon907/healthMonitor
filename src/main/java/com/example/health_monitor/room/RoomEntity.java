package com.example.health_monitor.room;

import com.example.health_monitor.common.entity.BaseTimeEntity;
import com.example.health_monitor.user_room.UserRoomEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="room_t")
@Getter
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RoomEntity extends BaseTimeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idx;
    @Column(nullable = false)
    private String title;
    @Setter
    @Column(unique = true, nullable = false)
    private String code;

    @OneToMany(mappedBy = "room", cascade = { CascadeType.MERGE, CascadeType.PERSIST }, orphanRemoval = true)
    @ToString.Exclude
    private List<UserRoomEntity> userRooms = new ArrayList<>();

    @Builder
    public RoomEntity(String title, String code) {
        this.title = title;
        this.code = code;
    }
}
