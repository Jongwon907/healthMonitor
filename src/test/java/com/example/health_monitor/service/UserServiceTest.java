package com.example.health_monitor.service;

import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.user.UserEntity;
import com.example.health_monitor.user.UserRepository;
import com.example.health_monitor.user.component.UserMapper;
import com.example.health_monitor.user.domain.Gender;
import com.example.health_monitor.user.domain.Role;
import com.example.health_monitor.user.dto.ReqUserDto;
import com.example.health_monitor.user.dto.ResUserDto;
import com.example.health_monitor.user.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private UserMapper userMapper;
    @Mock
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository, userMapper, bCryptPasswordEncoder);
    }

    @Test
    @DisplayName("회원 등록 시 비밀번호를 인코딩해서 저장한다")
    void save_encodesPasswordBeforePersisting() {
        // given
        ReqUserDto request = new ReqUserDto(
                "john",
                "plain-password",
                "존",
                "010-1111-1111",
                Gender.MALE,
                Role.USER
        );
        when(bCryptPasswordEncoder.encode("plain-password")).thenReturn("encoded-password");

        // when
        userService.save(request);

        // then
        ArgumentCaptor<UserEntity> captor = ArgumentCaptor.forClass(UserEntity.class);
        verify(userRepository).save(captor.capture());

        UserEntity savedUser = captor.getValue();
        assertThat(savedUser.getUsername()).isEqualTo("john");
        assertThat(savedUser.getNickname()).isEqualTo("존");
        assertThat(savedUser.getPassword()).isEqualTo("encoded-password");
        assertThat(savedUser.getRole()).isEqualTo(Role.USER);
    }

    @Test
    @DisplayName("유저 조회 시 매퍼 결과를 반환한다")
    void findById_returnsMappedResult() {
        // given
        Long userId = 1L;
        UserEntity user = UserEntity.builder()
                .username("john")
                .password("encoded")
                .nickname("존")
                .phoneNumber("010-1111-1111")
                .gender(Gender.MALE)
                .role(Role.USER)
                .build();
        ReflectionTestUtils.setField(user, "idx", userId);

        ResUserDto response = ResUserDto.builder()
                .idx(userId)
                .username("john")
                .nickname("존")
                .phoneNumber("010-1111-1111")
                .gender(Gender.MALE)
                .role(Role.USER)
                .build();

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userMapper.entityToResDto(user)).thenReturn(response);

        // when
        ResUserDto result = userService.findById(userId);

        // then
        assertThat(result).isSameAs(response);
    }

    @Test
    @DisplayName("없는 유저를 삭제하면 예외가 발생한다")
    void delete_whenUserDoesNotExist_throwsBusinessException() {
        // given
        Long userId = 404L;
        when(userRepository.existsById(userId)).thenReturn(false);

        // when / then
        assertThatThrownBy(() -> userService.delete(userId))
                .isInstanceOf(BusinessException.class)
                .extracting("errorCode")
                .isEqualTo(ErrorCode.RESOURCE_NOT_FOUND);

        verify(userRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("유저가 존재하면 삭제를 위임한다")
    void delete_whenUserExists_deletesById() {
        // given
        Long userId = 1L;
        when(userRepository.existsById(userId)).thenReturn(true);

        // when
        userService.delete(userId);

        // then
        verify(userRepository).deleteById(userId);
    }
}
