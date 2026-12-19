package com.example.health_monitor.note;

import com.example.health_monitor.common.dto.ResGenericDto;
import com.example.health_monitor.note.dto.ReqNoteDto;
import com.example.health_monitor.note.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notes")
public class NoteApiController {
    private final NoteService noteService;

    @DeleteMapping("/{note_id}")
    public ResponseEntity<?> deleteNote(@PathVariable(name = "note_id") Long noteId,
                                        @RequestParam Long userId) {
        return ResponseEntity.ok(ResGenericDto.of(noteService.deleteNote(noteId, userId), "메모 삭제 완료"));
    }
    @GetMapping
    public ResponseEntity<?> getNotes(@RequestParam("user_id") Long userId,
                                      @PageableDefault(direction = Sort.Direction.DESC, sort = "createdAt", size = 5) Pageable pageable) {
        return ResponseEntity.ok(ResGenericDto.of(noteService.getNotes(userId, pageable), "메모 불러오기 완료"));
    }

    @PostMapping
    public ResponseEntity<?> createNote(@RequestBody @Valid ReqNoteDto reqNoteDto) {
        return ResponseEntity.ok(ResGenericDto.of(noteService.createNote(reqNoteDto, reqNoteDto.getUserId()), "메모 작성 완료"));
    }
}
