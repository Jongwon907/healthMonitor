package com.example.health_monitor.note.component;

import com.example.health_monitor.note.NoteEntity;
import com.example.health_monitor.note.dto.ReqNoteDto;
import com.example.health_monitor.note.dto.ResNoteDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NoteMapper {
    NoteEntity reqDtoToEntity(ReqNoteDto reqNoteDto);
    ResNoteDto entityToResDto(NoteEntity noteEntity);
}
