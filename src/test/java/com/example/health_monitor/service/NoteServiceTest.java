//package com.example.health_monitor.service;
//
//import com.example.health_monitor.common.error.domain.ErrorCode;
//import com.example.health_monitor.common.error.exception.BusinessException;
//import com.example.health_monitor.note.NoteEntity;
//import com.example.health_monitor.note.NoteRepository;
//import com.example.health_monitor.note.component.NoteMapper;
//import com.example.health_monitor.note.dto.ReqNoteDto;
//import com.example.health_monitor.note.dto.ResNoteDto;
//import com.example.health_monitor.note.service.NoteService;
//import com.example.health_monitor.user.UserEntity;
//import com.example.health_monitor.user.UserRepository;
//import com.example.health_monitor.user.domain.Gender;
//import com.example.health_monitor.user.domain.Role;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.test.util.ReflectionTestUtils;
//
//import java.util.Optional;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.assertj.core.api.Assertions.assertThatThrownBy;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class NoteServiceTest {
//
//    @Mock
//    private NoteRepository noteRepository;
//    @Mock
//    private UserRepository userRepository;
//    @Mock
//    private NoteMapper noteMapper;
//
//    private NoteService noteService;
//
//    @BeforeEach
//    void setUp() {
//        noteService = new NoteService(noteRepository, userRepository, noteMapper);
//    }
//
//    @Test
//    @DisplayName("메모 작성 시 로그인 사용자를 작성자로 연결한다")
//    void createNote_assignsOwnerAndReturnsMappedResult() {
//        // given
//        Long loginUserId = 1L;
//        ReqNoteDto request = new ReqNoteDto("복약 기록", "/note/1.png");
//        UserEntity user = createUser(loginUserId);
//        NoteEntity mappedEntity = NoteEntity.builder()
//                .content(request.getContent())
//                .build();
//        ResNoteDto response = new ResNoteDto();
//
//        when(userRepository.findById(loginUserId)).thenReturn(Optional.of(user));
//        when(noteMapper.reqDtoToEntity(request)).thenReturn(mappedEntity);
//        when(noteMapper.entityToResDto(mappedEntity)).thenReturn(response);
//
//        // when
//        ResNoteDto result = noteService.createNote(request, loginUserId);
//
//        // then
//        assertThat(result).isSameAs(response);
//        assertThat(mappedEntity.getUser()).isSameAs(user);
//        verify(noteRepository).save(mappedEntity);
//    }
//
//    @Test
//    @DisplayName("메모 작성 시 사용자가 없으면 예외가 발생한다")
//    void createNote_whenUserDoesNotExist_throwsBusinessException() {
//        // given
//        Long loginUserId = 999L;
//        ReqNoteDto request = new ReqNoteDto("제목", "내용", null);
//        when(userRepository.findById(loginUserId)).thenReturn(Optional.empty());
//
//        // when / then
//        assertThatThrownBy(() -> noteService.createNote(request, loginUserId))
//                .isInstanceOf(BusinessException.class)
//                .extracting("errorCode")
//                .isEqualTo(ErrorCode.RESOURCE_NOT_FOUND);
//
//        verify(noteRepository, never()).save(any());
//    }
//
//    @Test
//    @DisplayName("본인 메모가 아니면 삭제할 수 없다")
//    void deleteNote_whenOwnerDoesNotMatch_throwsForbidden() {
//        // given
//        Long noteId = 10L;
//        Long loginUserId = 2L;
//        UserEntity owner = createUser(1L);
//        NoteEntity note = NoteEntity.builder()
//                .title("제목")
//                .content("내용")
//                .user(owner)
//                .build();
//        ReflectionTestUtils.setField(note, "idx", noteId);
//
//        when(noteRepository.findById(noteId)).thenReturn(Optional.of(note));
//
//        // when / then
//        assertThatThrownBy(() -> noteService.deleteNote(noteId, loginUserId))
//                .isInstanceOf(BusinessException.class)
//                .extracting("errorCode")
//                .isEqualTo(ErrorCode.FORBIDDEN);
//
//        verify(noteRepository, never()).deleteById(anyLong());
//    }
//
//    @Test
//    @DisplayName("본인 메모는 삭제 후 메모 ID를 반환한다")
//    void deleteNote_whenOwnerMatches_deletesAndReturnsId() {
//        // given
//        Long noteId = 10L;
//        Long loginUserId = 1L;
//        UserEntity owner = createUser(loginUserId);
//        NoteEntity note = NoteEntity.builder()
//                .title("제목")
//                .content("내용")
//                .user(owner)
//                .build();
//        ReflectionTestUtils.setField(note, "idx", noteId);
//
//        when(noteRepository.findById(noteId)).thenReturn(Optional.of(note));
//
//        // when
//        Long result = noteService.deleteNote(noteId, loginUserId);
//
//        // then
//        assertThat(result).isEqualTo(noteId);
//        verify(noteRepository).deleteById(noteId);
//    }
//
//    private UserEntity createUser(Long id) {
//        UserEntity user = UserEntity.builder()
//                .username("user" + id)
//                .password("encoded")
//                .nickname("사용자" + id)
//                .phoneNumber("010-0000-0000")
//                .gender(Gender.MALE)
//                .role(Role.USER)
//                .build();
//        ReflectionTestUtils.setField(user, "idx", id);
//        return user;
//    }
//}
