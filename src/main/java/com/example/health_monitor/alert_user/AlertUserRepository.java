package com.example.health_monitor.alert_user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AlertUserRepository extends JpaRepository<AlertUserEntity, Long> {
    Optional<AlertUserEntity> findByAlert_IdxAndUser_Idx(Long alertId, Long userId);
}
