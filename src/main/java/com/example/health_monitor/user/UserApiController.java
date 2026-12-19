package com.example.health_monitor.user;

import com.example.health_monitor.common.dto.ResGenericDto;
import com.example.health_monitor.user.dto.ResTokenDto;
import com.example.health_monitor.user.dto.ReqUserDto;
import com.example.health_monitor.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserApiController {
    private final UserService userService;

    @GetMapping("/{user_id}")
    public ResponseEntity<?> getUser(@PathVariable("user_id") Long userId) {
        return ResponseEntity.ok(ResGenericDto.of(userService.findById(userId), "유저 읽기 완료"));
    }
    @DeleteMapping("/{user_id}")
    public ResponseEntity<?> deleteUser(@PathVariable("user_id") Long userId) {
        userService.delete(userId);

        return ResponseEntity.ok(ResGenericDto.of(userId, "유저 삭제 완료"));
    }

    @PostMapping
    public ResponseEntity<?> registerUser(@Valid @RequestBody ReqUserDto reqUserDto) {
        return ResponseEntity.ok(ResGenericDto.of(userService.save(reqUserDto),"회원이 등록되었습니다."));
    }

    @GetMapping("/token")
    public ResponseEntity<?> getToken(@RequestParam Long userId) {
        return ResponseEntity.ok(userService.getToken(userId));
    }
}
