package com.example.group5.controller;

import com.example.group5.dto.ChatMessageDTO;
import com.example.group5.dto.MessageDTO;
import com.example.group5.dto.MessageResponseDTO;
import com.example.group5.entity.Conversation;
import com.example.group5.entity.Message;
import com.example.group5.repositpry.ConversationRepository;
import com.example.group5.repositpry.MessageRepository;
import com.example.group5.service.ChatService;
import com.example.group5.service.OnlineUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.time.LocalDateTime;

//@Controller
//@RequiredArgsConstructor
//public class ChatController {
//    private final SimpMessagingTemplate messagingTemplate;
//    private final ChatService chatService;
//    private final OnlineUserService onlineService;
//
//    @MessageMapping("/chat.send") // Lưu ý: Frontend phải gửi tới /app/chat.send
//    public void sendMessage(@Payload MessageDTO chatMessage, Principal principal) {
//        // Lấy email từ token để đảm bảo an toàn
//        String senderEmail = principal.getName();
//        chatMessage.setSenderEmail(senderEmail);
//
//        // 1. Lưu vào Database
//        MessageDTO savedMsg = chatService.saveMessage(chatMessage);
//
//        // 2. Gửi tin nhắn vào TOPIC của cuộc trò chuyện
//        // Đường dẫn này phải khớp 100% với cái Frontend đang subscribe
//        String destination = "/topic/messages/" + savedMsg.getConversationId();
//
//        System.out.println("🚀 Bắn tin nhắn tới topic: " + destination);
//        System.out.println("📩 Nội dung message: " + savedMsg);
//        messagingTemplate.convertAndSend(destination, savedMsg);
//    }
//
//    @MessageMapping("/ping")
//    public void ping(Principal principal) {
//        if (principal != null) {
//            onlineService.userOnline(principal.getName(), "ping");
//        }
//    }
//}

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final ChatService chatService;
    private final OnlineUserService onlineService;

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload MessageDTO chatMessage, Principal principal) {
        chatMessage.setSenderEmail(principal.getName());
        MessageDTO savedMsg = chatService.saveMessage(chatMessage);

        String destination = "/topic/messages/" + savedMsg.getConversationId();
        messagingTemplate.convertAndSend(destination, savedMsg);
    }

    @MessageMapping("/ping")
    public void ping(Principal principal) {
        if (principal != null) onlineService.userOnline(principal.getName(), "ping");
    }
}