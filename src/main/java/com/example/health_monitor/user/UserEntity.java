package com.example.health_monitor.user;

import com.example.health_monitor.alert_user.AlertUserEntity;
import com.example.health_monitor.bio_data.BioDataEntity;
import com.example.health_monitor.common.entity.BaseTimeEntity;
import com.example.health_monitor.user.domain.Gender;
import com.example.health_monitor.user.domain.Role;
import com.example.health_monitor.user_room.UserRoomEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="user_t")
@Getter
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserEntity extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idx;
    @Column(nullable = false)
    private String nickname;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false)
    private String password;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Role role;
    private String phoneNumber;
    private String token;
    @Enumerated(value = EnumType.STRING)
    private Gender gender;
    @OneToMany(mappedBy = "user", cascade = { CascadeType.MERGE,CascadeType.PERSIST }, orphanRemoval = true)
    @ToString.Exclude
    private List<BioDataEntity> biodata = new ArrayList<>();
    @OneToMany(mappedBy = "user", cascade = { CascadeType.MERGE,CascadeType.PERSIST }, orphanRemoval = true)
    @ToString.Exclude
    private List<AlertUserEntity> alertUsers = new ArrayList<>();
    @OneToMany(mappedBy = "user", cascade = { CascadeType.MERGE,CascadeType.PERSIST }, orphanRemoval = true)
    @ToString.Exclude
    private List<UserRoomEntity> userRooms = new ArrayList<>();

    @Builder
    public UserEntity(String nickname,String username, String password, String phoneNumber, Gender gender, Role role, String token) {
        this.nickname = nickname;
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.role = role;
        this.token = token;
    }
}
