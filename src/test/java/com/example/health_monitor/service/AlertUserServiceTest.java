package com.example.health_monitor.service;

import com.example.health_monitor.alert.AlertEntity;
import com.example.health_monitor.alert.AlertRepository;
import com.example.health_monitor.alert.component.AlertMapper;
import com.example.health_monitor.alert.dto.ResAlertDto;
import com.example.health_monitor.alert_user.AlertUserEntity;
import com.example.health_monitor.alert_user.AlertUserRepository;
import com.example.health_monitor.alert_user.service.AlertUserService;
import com.example.health_monitor.bio_data.domain.Status;
import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.user.UserEntity;
import com.example.health_monitor.user.UserRepository;
import com.example.health_monitor.user.domain.Gender;
import com.example.health_monitor.user.domain.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlertUserServiceTest {

    @Mock
    private AlertRepository alertRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private AlertUserRepository alertUserRepository;
    @Mock
    private AlertMapper alertMapper;

    private AlertUserService alertUserService;

    @BeforeEach
    void setUp() {
        alertUserService = new AlertUserService(alertRepository, userRepository, alertUserRepository, alertMapper);
    }

    @Test
    @DisplayName("유저 알림 조회 시 읽음 상태를 true 로 변경한다")
    void getUserAlert_marksUnreadAlertAsRead() {
        // given
        Long alertId = 10L;
        Long userId = 20L;
        AlertEntity alert = AlertEntity.builder()
                .content("위험 수치 감지")
                .build();
        ResAlertDto response = ResAlertDto.builder().idx(alertId).content("위험 수치 감지").build();
        AlertUserEntity alertUser = AlertUserEntity.builder()
                .alert(alert)
                .user(createUser(userId))
                .build();

        when(alertUserRepository.findByAlert_IdxAndUser_Idx(alertId, userId)).thenReturn(Optional.of(alertUser));
        when(alertMapper.entityToResDto(alert)).thenReturn(response);

        // when
        ResAlertDto result = alertUserService.getUserAlert(alertId, userId);

        // then
        assertThat(result).isSameAs(response);
        assertThat(alertUser.getIsRead()).isTrue();
    }

    @Test
    @DisplayName("연결된 유저 알림이 없으면 예외가 발생한다")
    void getUserAlert_whenMappingDoesNotExist_throwsBusinessException() {
        // given
        when(alertUserRepository.findByAlert_IdxAndUser_Idx(1L, 2L)).thenReturn(Optional.empty());

        // when / then
        assertThatThrownBy(() -> alertUserService.getUserAlert(1L, 2L))
                .isInstanceOf(BusinessException.class)
                .extracting("errorCode")
                .isEqualTo(ErrorCode.RESOURCE_NOT_FOUND);
    }

    @Test
    @DisplayName("알림과 사용자가 모두 존재하면 연결 엔티티를 저장한다")
    void linkAlertToUser_persistsRelation() {
        // given
        Long alertId = 10L;
        Long userId = 20L;
        AlertEntity alert = AlertEntity.builder()
                .content("방 참가")
                .build();
        UserEntity user = createUser(userId);
        AlertUserEntity saved = AlertUserEntity.builder().alert(alert).user(user).build();
        ReflectionTestUtils.setField(saved, "idx", 30L);

        when(alertRepository.findById(alertId)).thenReturn(Optional.of(alert));
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(alertUserRepository.save(any(AlertUserEntity.class))).thenReturn(saved);

        // when
        Long result = alertUserService.linkAlertToUser(alertId, userId);

        // then
        assertThat(result).isEqualTo(30L);
        ArgumentCaptor<AlertUserEntity> captor = ArgumentCaptor.forClass(AlertUserEntity.class);
        verify(alertUserRepository).save(captor.capture());
        assertThat(captor.getValue().getAlert()).isSameAs(alert);
        assertThat(captor.getValue().getUser()).isSameAs(user);
    }

    private UserEntity createUser(Long id) {
        UserEntity user = UserEntity.builder()
                .username("user" + id)
                .password("encoded")
                .nickname("사용자" + id)
                .phoneNumber("010-0000-0000")
                .gender(Gender.MALE)
                .role(Role.USER)
                .build();
        ReflectionTestUtils.setField(user, "idx", id);
        return user;
    }
}
