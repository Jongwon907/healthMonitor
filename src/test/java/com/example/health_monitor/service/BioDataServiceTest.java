//package com.example.health_monitor.service;
//
//import com.example.health_monitor.listener.AlertGenerator;
//import com.example.health_monitor.alert.domain.Category;
//import com.example.health_monitor.bio_data.BioDataEntity;
//import com.example.health_monitor.bio_data.BioDataRepository;
//import com.example.health_monitor.bio_data.component.BioDataMapper;
//import com.example.health_monitor.bio_data.domain.Status;
//import com.example.health_monitor.bio_data.dto.ReqBioDataDto;
//import com.example.health_monitor.bio_data.dto.ResBioDataDto;
//import com.example.health_monitor.bio_data.service.BioDataService;
//import com.example.health_monitor.common.error.domain.ErrorCode;
//import com.example.health_monitor.common.error.exception.BusinessException;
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
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class BioDataServiceTest {
//
//    @Mock
//    private BioDataRepository bioDataRepository;
//    @Mock
//    private BioDataAnalyzer bioDataAnalyzer;
//    @Mock
//    private AlertGenerator alertGenerator;
//    @Mock
//    private BioDataMapper bioDataMapper;
//    @Mock
//    private UserRepository userRepository;
//
//    private BioDataService bioDataService;
//
//    @BeforeEach
//    void setUp() {
//        bioDataService = new BioDataService(
//                bioDataRepository,
//                bioDataAnalyzer,
//                alertGenerator,
//                bioDataMapper,
//                userRepository
//        );
//    }
//
//    @Test
//    @DisplayName("정상 바이오 데이터는 저장하지만 알림은 생성하지 않는다")
//    void saveBioData_whenStatusIsNormal_doesNotGenerateAlert() {
//        // given
//        Long loginUserId = 1L;
//        ReqBioDataDto request = new ReqBioDataDto(80, 1200, 98, 120, 80);
//        UserEntity user = createUser(loginUserId);
//        BioDataEntity mappedEntity = BioDataEntity.builder()
//                .heartRate(request.getHeartRate())
//                .activity(request.getActivity())
//                .oxygenSaturation(request.getOxygenSaturation())
//                .maxBlood(request.getMaxBlood())
//                .minBlood(request.getMinBlood())
//                .build();
//        ReflectionTestUtils.setField(mappedEntity, "idx", 10L);
//
//        ResBioDataDto response = ResBioDataDto.builder()
//                .idx(10L)
//                .heartRate(80)
//                .activity(1200)
//                .oxygenSaturation(98)
//                .maxBlood(120)
//                .minBlood(80)
//                .build();
//
//        when(userRepository.findById(loginUserId)).thenReturn(Optional.of(user));
//        when(bioDataMapper.reqDtoToEntity(request)).thenReturn(mappedEntity);
//        when(bioDataRepository.save(mappedEntity)).thenReturn(mappedEntity);
//        when(bioDataMapper.entityToResDto(mappedEntity)).thenReturn(response);
//
//        // when
//        ResBioDataDto result = bioDataService.saveBioData(request);
//
//        // then
//        assertThat(result).isSameAs(response);
//        assertThat(mappedEntity.getUser()).isSameAs(user);
//        verify(alertGenerator, never()).generate(any(), any(), any(), any());
//    }
//
//    @Test
//    @DisplayName("위험 바이오 데이터는 저장 후 알림을 생성한다")
//    void saveBioData_whenStatusIsEmergency_generatesAlert() {
//        // given
//        Long loginUserId = 1L;
////        ReqBioDataDto request = new ReqBioDataDto(200, 85, 180, 120);
//        UserEntity user = createUser(loginUserId);
//        BioDataEntity mappedEntity = BioDataEntity.builder()
//                .heartRate(request.getHeartRate())
//                .activity(request.getActivity())
//                .oxygenSaturation(request.getOxygenSaturation())
//                .maxBlood(request.getMaxBlood())
//                .minBlood(request.getMinBlood())
//                .build();
//        ReflectionTestUtils.setField(mappedEntity, "idx", 20L);
//
//        ResBioDataDto response = ResBioDataDto.builder().idx(20L).build();
//
//        when(userRepository.findById(loginUserId)).thenReturn(Optional.of(user));
//        when(bioDataMapper.reqDtoToEntity(request)).thenReturn(mappedEntity);
//        when(bioDataRepository.save(mappedEntity)).thenReturn(mappedEntity);
//        when(bioDataAnalyzer.analyze(request)).thenReturn(Status.EMERGENCY);
//        when(bioDataMapper.entityToResDto(mappedEntity)).thenReturn(response);
//
//        // when
//        ResBioDataDto result = bioDataService.saveBioData(request, loginUserId);
//
//        // then
//        assertThat(result).isSameAs(response);
//        verify(alertGenerator).generate(Category.BIO_DATA, Status.EMERGENCY, mappedEntity, user);
//    }
//
//    @Test
//    @DisplayName("로그인 사용자가 없으면 바이오 데이터를 저장하지 않는다")
//    void saveBioData_whenUserDoesNotExist_throwsBusinessException() {
//        // given
//        Long loginUserId = 404L;
//        ReqBioDataDto request = new ReqBioDataDto(80, 1000, 99, 120, 80);
//        when(userRepository.findById(loginUserId)).thenReturn(Optional.empty());
//
//        // when / then
//        assertThatThrownBy(() -> bioDataService.saveBioData(request, loginUserId))
//                .isInstanceOf(BusinessException.class)
//                .extracting("errorCode")
//                .isEqualTo(ErrorCode.RESOURCE_NOT_FOUND);
//
//        verify(bioDataRepository, never()).save(any());
//        verify(alertGenerator, never()).generate(any(), any(), any(), any());
//    }
//
//    private UserEntity createUser(Long id) {
//        UserEntity user = UserEntity.builder()
//                .username("tester")
//                .password("encoded-password")
//                .nickname("테스터")
//                .phoneNumber("010-0000-0000")
//                .gender(Gender.MALE)
//                .role(Role.USER)
//                .build();
//        ReflectionTestUtils.setField(user, "idx", id);
//        return user;
//    }
//}
