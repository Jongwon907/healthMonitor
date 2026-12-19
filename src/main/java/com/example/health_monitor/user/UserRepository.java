package com.example.health_monitor.user;

import com.example.health_monitor.user.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Boolean existsByNickname(String nickname);
    Optional<UserEntity> findByUsernameAndRole(String username, Role role);
    Optional<UserEntity> findByUsername(String username);
}
