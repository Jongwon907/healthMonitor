package com.example.health_monitor.room;

import com.example.health_monitor.common.dto.ResGenericDto;
import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.room.dto.ReqRoomDto;
import com.example.health_monitor.room.dto.ResRoomDto;
import com.example.health_monitor.room.service.RoomParticipantService;
import com.example.health_monitor.room.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
@Slf4j
public class RoomApiController {
    private final RoomService roomService;
    private final RoomParticipantService roomParticipantService;

    @GetMapping("/{room_id}")
    public ResponseEntity<?> getRoom(@PathVariable("room_id") Long roomId) {
        return ResponseEntity.ok(ResGenericDto.of(roomService.findById(roomId), "방 조회 완료"));
    }
    @GetMapping("/code")
    public ResponseEntity<ResGenericDto<ResRoomDto>> getRoomCode(@RequestParam("user_id") Long userId) {
        return ResponseEntity.ok(ResGenericDto.of(roomParticipantService.findRoomByUser_Idx(userId), "조회 완료"));
    }

    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody @Valid ReqRoomDto reqRoomDto) {
        log.info("req : {}", reqRoomDto);
        var room = roomService.save(reqRoomDto);
        log.info("room : {}", room);

        var userRoomId = roomParticipantService.participantsUser(room.getIdx(), reqRoomDto.getUserId());
        return ResponseEntity.ok(ResGenericDto.of(room, "방 생성 및 참가 완료"));
    }
    @PostMapping("/join")
    public ResponseEntity<?> joinRoom(@RequestParam("user_id") Long userId,
                                      @RequestParam String code) {
        var roomDto = roomParticipantService.participantsUser(code,userId);
        return ResponseEntity.ok(ResGenericDto.of(roomDto, "방 참가 완료"));
    }

    @GetMapping("/{room_id}/members")
    public ResponseEntity<?> getRoomMembers(@PathVariable("room_id") Long roomId,
                                            @PageableDefault(size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        var members = roomParticipantService.getMembersByRoomId(roomId,pageable);
        log.info("members: {}",members.getData());
        return ResponseEntity.ok(members);
    }
    @DeleteMapping("/{room_id}/users/{user_id}")
    public ResponseEntity<?> quitRoom(@PathVariable("room_id") Long roomId,
                                      @PathVariable("user_id") Long userId) {
//        if(!userId.equals(loginUserId.getIdx()))
//            throw new BusinessException(ErrorCode.FORBIDDEN);
        var userRoomId = roomParticipantService.delete(roomId, userId);

        return ResponseEntity.ok(ResGenericDto.of(userRoomId, "방 나기가 완료"));
    }
}
