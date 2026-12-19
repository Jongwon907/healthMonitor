package com.example.health_monitor.note.service;

import com.example.health_monitor.common.dto.ResPageDto;
import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.note.component.NoteMapper;
import com.example.health_monitor.note.NoteRepository;
import com.example.health_monitor.note.dto.ReqNoteDto;
import com.example.health_monitor.note.dto.ResNoteDto;
import com.example.health_monitor.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class NoteService {
    private final NoteRepository noteRepository;
    private final UserRepository userRepository;
    private final NoteMapper noteMapper;

    public ResNoteDto createNote(ReqNoteDto reqNoteDto, Long loginUserId) {
        var user = userRepository.findById(loginUserId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        var note = noteMapper.reqDtoToEntity(reqNoteDto);
        note.setUser(user);
        noteRepository.save(note);
        return noteMapper.entityToResDto(note);
    }
    public Long deleteNote(Long noteId, Long loginUserId) {
        var note = noteRepository.findById(noteId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        if(!note.getUser().getIdx().equals(loginUserId))
            throw new BusinessException(ErrorCode.FORBIDDEN);

        noteRepository.deleteById(noteId);
        return noteId;
    }
    public ResPageDto<ResNoteDto> getNotes(Long userId, Pageable pageable) {
        if(!userRepository.existsById(userId))
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND);


        var notes = noteRepository.findByUser_Idx(userId, pageable);
        return ResPageDto.<ResNoteDto>builder().page(notes).build();
    }
}
