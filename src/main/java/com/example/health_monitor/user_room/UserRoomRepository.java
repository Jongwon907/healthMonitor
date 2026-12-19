package com.example.health_monitor.user_room;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoomRepository extends JpaRepository<UserRoomEntity, Long> {
    Optional<UserRoomEntity> findByUser_IdxAndRoom_Idx(Long userId, Long roomId);
    Boolean existsByRoom_Idx(Long roomId);
    List<UserRoomEntity> findByUser_Idx(Long userId);
}
