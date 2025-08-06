package com.bitway.push.service;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class PushNotificationService {

    public void sendMessageTo(String targetToken, String title, String body) throws Exception {
        Message message = Message.builder()
                .setToken(targetToken)
                .setNotification(Notification.builder()
                        .setTitle(title)
                        .setBody(body)
                        .build())
                .build();

        String response = FirebaseMessaging.getInstance().send(message);
        System.out.println("푸시 전송 성공: " + response);
    }

    @Scheduled(cron = "0 0/5 * * * ?")  // 매 5분마다 실행
    public void scheduledPush() {
        // 조건에 맞는 사용자 목록을 조회해 푸시 전송
        System.out.println("[스케줄러] 푸시 전송 로직 실행 (예시)");
    }
}