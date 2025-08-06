package com.bitway.push.controller;

import com.bitway.push.service.PushNotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/push")
public class PushController {

    private final PushNotificationService pushService;

    public PushController(PushNotificationService pushService) {
        this.pushService = pushService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendPush(@RequestParam String token) {
        try {
            pushService.sendMessageTo(token, "BitWay 알림", "테스트 메시지입니다.");
            return ResponseEntity.ok("푸시 전송 성공");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("푸시 전송 실패: " + e.getMessage());
        }
    }
}