package com.example.health_monitor.bio_data;

import com.example.health_monitor.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BioDataRepositoryTest {
    @Autowired
    BioDataRepository bioDataRepository;
    @Autowired
    UserRepository userRepository;

    @Test
    void create() {
//        var user = userRepository.findById(3L).orElseThrow();
//        bioDataRepository.save(
//            BioDataEntity.builder()
//                .user(user)
//                .activity(30)
//                .heartRate(80)
//                .maxBlood(120)
//                .minBlood(78)
//                .oxygenSaturation(98)
//                .build()
//        );
    }
}