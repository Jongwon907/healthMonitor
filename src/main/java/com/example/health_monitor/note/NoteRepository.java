package com.example.health_monitor.note;

import com.example.health_monitor.note.dto.ResNoteDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteRepository extends JpaRepository<NoteEntity, Long> {
    @Query("""
            select new com.example.health_monitor.note.dto.ResNoteDto(
                n.idx,
                n.content,
                n.createdAt
            ) from NoteEntity n
            where n.user.idx = :user_id
            """)
    Page<ResNoteDto> findByUser_Idx(@Param("user_id") Long userId, Pageable pageable);
}
