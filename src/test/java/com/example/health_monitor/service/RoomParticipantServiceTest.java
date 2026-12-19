//package com.example.health_monitor.service;
//
//import com.example.health_monitor.common.error.domain.ErrorCode;
//import com.example.health_monitor.common.error.exception.BusinessException;
//import com.example.health_monitor.room.RoomEntity;
//import com.example.health_monitor.room.RoomRepository;
//import com.example.health_monitor.room.service.RoomParticipantService;
//import com.example.health_monitor.user.UserEntity;
//import com.example.health_monitor.user.UserRepository;
//import com.example.health_monitor.user.domain.Gender;
//import com.example.health_monitor.user.domain.Role;
//import com.example.health_monitor.user_room.UserRoomEntity;
//import com.example.health_monitor.user_room.UserRoomRepository;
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
//class RoomParticipantServiceTest {
//
//    @Mock
//    private UserRoomRepository userRoomRepository;
//    @Mock
//    private RoomRepository roomRepository;
//    @Mock
//    private UserRepository userRepository;
//
//    private RoomParticipantService roomParticipantService;
//
//    @BeforeEach
//    void setUp() {
//        roomParticipantService = new RoomParticipantService(userRoomRepository, roomRepository, userRepository);
//    }
//
//    @Test
//    @DisplayName("방 참가 시 사용자와 방을 연결한 userRoom ID를 반환한다")
//    void save_linksUserAndRoom() {
//        // given
//        Long roomId = 10L;
//        Long userId = 20L;
//        RoomEntity room = createRoom(roomId);
//        UserEntity user = createUser(userId);
//        UserRoomEntity savedEntity = UserRoomEntity.builder().room(room).user(user).build();
//        ReflectionTestUtils.setField(savedEntity, "idx", 30L);
//
//        when(roomRepository.findById(roomId)).thenReturn(Optional.of(room));
//        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
//        when(userRoomRepository.save(any(UserRoomEntity.class))).thenReturn(savedEntity);
//
//        // when
//        Long result = roomParticipantService.participantsUser(roomId, userId);
//
//        // then
//        assertThat(result).isEqualTo(30L);
//        verify(userRoomRepository).save(any(UserRoomEntity.class));
//    }
//
//    @Test
//    @DisplayName("사용자-방 연결이 없으면 퇴장 시 예외가 발생한다")
//    void delete_whenMappingDoesNotExist_throwsBusinessException() {
//        // given
//        when(userRoomRepository.findByUser_IdxAndRoom_Idx(1L, 2L)).thenReturn(Optional.empty());
//
//        // when / then
//        assertThatThrownBy(() -> roomParticipantService.delete(2L, 1L))
//                .isInstanceOf(BusinessException.class)
//                .extracting("errorCode")
//                .isEqualTo(ErrorCode.RESOURCE_NOT_FOUND);
//    }
//
//    @Test
//    @DisplayName("마지막 참가자가 나가면 방도 함께 삭제한다")
//    void delete_whenLastParticipantLeaves_deletesRoomToo() {
//        // given
//        Long roomId = 10L;
//        Long userId = 20L;
//        UserEntity user = createUser(userId);
//        RoomEntity room = createRoom(roomId);
//        UserRoomEntity userRoom = UserRoomEntity.builder().room(room).user(user).build();
//        ReflectionTestUtils.setField(userRoom, "idx", 40L);
//
//        when(userRoomRepository.findByUser_IdxAndRoom_Idx(userId, roomId)).thenReturn(Optional.of(userRoom));
//        when(userRoomRepository.existsByRoom_Idx(roomId)).thenReturn(false);
//
//        // when
//        Long result = roomParticipantService.delete(roomId, userId);
//
//        // then
//        assertThat(result).isEqualTo(40L);
//        verify(userRoomRepository).deleteById(40L);
//        verify(roomRepository).delete(room);
//    }
//
//    @Test
//    @DisplayName("다른 참가자가 남아 있으면 방은 삭제하지 않는다")
//    void delete_whenParticipantsRemain_keepsRoom() {
//        // given
//        Long roomId = 10L;
//        Long userId = 20L;
//        UserEntity user = createUser(userId);
//        RoomEntity room = createRoom(roomId);
//        UserRoomEntity userRoom = UserRoomEntity.builder().room(room).user(user).build();
//        ReflectionTestUtils.setField(userRoom, "idx", 40L);
//
//        when(userRoomRepository.findByUser_IdxAndRoom_Idx(userId, roomId)).thenReturn(Optional.of(userRoom));
//        when(userRoomRepository.existsByRoom_Idx(roomId)).thenReturn(true);
//
//        // when
//        Long result = roomParticipantService.delete(roomId, userId);
//
//        // then
//        assertThat(result).isEqualTo(40L);
//        verify(userRoomRepository).deleteById(40L);
//        verify(roomRepository, never()).delete(any(RoomEntity.class));
//    }
//
//    private RoomEntity createRoom(Long id) {
//        RoomEntity room = RoomEntity.builder()
//                .title("보호자 방")
//                .build();
//        ReflectionTestUtils.setField(room, "idx", id);
//        return room;
//    }
//
//    private UserEntity createUser(Long id) {
//        UserEntity user = UserEntity.builder()
//                .username("user" + id)
//                .password("encoded")
//                .nickname("사용자" + id)
//                .phoneNumber("010-0000-0000")
//                .gender(Gender.FEMALE)
//                .role(Role.USER)
//                .build();
//        ReflectionTestUtils.setField(user, "idx", id);
//        return user;
//    }
//}
