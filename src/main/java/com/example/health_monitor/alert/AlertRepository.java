package com.example.health_monitor.alert;

import com.example.health_monitor.alert.dto.ResAlertDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertRepository extends JpaRepository<AlertEntity, Long> {
    @Query("""
            select new com.example.health_monitor.alert.dto.ResAlertDto(
                a.idx,
                a.content,
                a.createdAt
            ) from AlertEntity a
            join a.alertUsers au
            where au.user.idx = :user_id
            """)
    Page<ResAlertDto> findByUser_Idx(@Param("user_id") Long userId, Pageable pageable);
}
