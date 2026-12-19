package com.example.health_monitor.room;

import com.example.health_monitor.room.dto.ResRoomDto;
import com.example.health_monitor.user_room.dto.ResUserBioDataDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<RoomEntity, Long> {
    Optional<RoomEntity> findByCode(String code);
    @Query("""
                select new com.example.health_monitor.user_room.dto.ResUserBioDataDto(
                    u.nickname,
                    b.oxygenSaturation,
                    b.heartRate,
                    n.content
                )from RoomEntity as r
                join UserRoomEntity as ur on r.idx = ur.room.idx
                join UserEntity as u on ur.user.idx = u.idx
                left join BioDataEntity as b on b.idx = (
                    select max(b2.idx) from BioDataEntity b2 where b2.user.idx = u.idx
                )
                left join NoteEntity as n on n.idx = (
                    select max(n2.idx) from NoteEntity n2 where n2.user.idx = u.idx
                )
                where r.idx= :roomId
            """)
    Page<ResUserBioDataDto> findUserBioDataById(@Param("roomId")Long roomId, Pageable pageable);
}
