package com.example.group5.config;

import com.example.group5.service.OnlineUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
@RequiredArgsConstructor
public class WebSocketEventListener {

    private final SimpMessageSendingOperations messagingTemplate;
    // Thay bằng RedisTemplate nếu dùng Production thật
    public static final Set<String> onlineUsers = ConcurrentHashMap.newKeySet();

    @EventListener
    public void handleWebSocketConnectListener(SessionConnectedEvent event) { // Thêm chữ 'ed'
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        if (headerAccessor.getUser() != null) {
            String email = headerAccessor.getUser().getName();
            onlineUsers.add(email);
            log.info("🟢 User Online: {}", email);
        }
    }

    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        if (headerAccessor.getUser() != null) {
            String email = headerAccessor.getUser().getName();
            onlineUsers.remove(email);

            // Thông báo user vừa offline
            messagingTemplate.convertAndSend("/topic/public", email + " left");
            log.info("User Offline: {}", email);
        }
    }
}


//public class WebSocketEventListener {
//
//    private final SimpMessageSendingOperations messagingTemplate;
//    private final OnlineUserService onlineService; // 👈 thêm
//
//    @EventListener
//    public void handleWebSocketConnectListener(SessionConnectEvent event) {
//        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
//
//        if (accessor.getUser() != null) {
//            String email = accessor.getUser().getName();
//            System.out.println("🟢 CONNECTED: " + email + " (session: " + accessor.getSessionId() + ")");
//            onlineService.userOnline(email, accessor.getSessionId());
//            messagingTemplate.convertAndSend("/topic/online", "update");
//        }
//    }
//
//    @EventListener
//    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
//        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
//        if (accessor.getUser() != null) {
//            String email = accessor.getUser().getName();
//            System.out.println("🔴 DISCONNECTED: " + email + " (session: " + accessor.getSessionId() + ")");
//            onlineService.userOffline(email, accessor.getSessionId());
//            messagingTemplate.convertAndSend("/topic/online", "update");
//        }
//    }
//}