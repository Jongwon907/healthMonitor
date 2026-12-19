package com.example.health_monitor.alert_user;

import com.example.health_monitor.alert_user.service.AlertUserService;
import com.example.health_monitor.common.dto.ResGenericDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AlertUserApiController {
    private final AlertUserService alertUserService;

    @GetMapping("/users/{user_id}/alerts/{alert_id}")
    public ResponseEntity<?> getAlert(@PathVariable(name = "alert_id") Long alertId,
                                      @PathVariable(name = "user_id") Long userId) {
        return ResponseEntity.ok(ResGenericDto.of(alertUserService.getUserAlert(alertId,userId), "알림 조회 완료"));
    }
//    @GetMapping("/users/{user_id}/alerts")
//    public ResponseEntity<?> getAlerts(@PathVariable(name = "user_id") Long userId) {
//        return ResponseEntity.ok(ResGenericDto.of(alertUserService.getUserAlert(userId), "알림 조회 완료"));
//    }
}
