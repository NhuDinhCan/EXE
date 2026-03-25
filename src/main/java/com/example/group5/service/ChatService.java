package com.example.group5.service;

import com.example.group5.dto.ChatResponse;
import com.example.group5.dto.ConversationDTO;
import com.example.group5.dto.MessageDTO;
import com.example.group5.dto.MessageResponseDTO;
import com.example.group5.entity.Conversation;
import com.example.group5.entity.Message;
import com.example.group5.entity.User;
import com.example.group5.repositpry.ConversationRepository;
import com.example.group5.repositpry.MessageRepository;
import com.example.group5.repositpry.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

//@Service
//@RequiredArgsConstructor
//public class ChatService {
//    private final MessageRepository messageRepository;
//    private final ConversationRepository conversationRepository;
//    private final UserRepository userRepository;
//
//    public MessageDTO saveMessage(MessageDTO dto) {
//        Message message = Message.builder()
//                .conversationId(dto.getConversationId())
//                .senderEmail(dto.getSenderEmail())
//                .content(dto.getContent())
//                .createdAt(LocalDateTime.now())
//                .build();
//        Message saved = messageRepository.save(message);
//        dto.setId(saved.getId());
//        dto.setCreatedAt(saved.getCreatedAt());
//        return dto;
//    }
//
//    public ChatResponse getMessageHistory(Long conversationId, int page, int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        Slice<Message> messageSlice = messageRepository.findByConversationIdOrderByCreatedAtDesc(conversationId, pageable);
//
//        List<MessageDTO> dtos = messageSlice.getContent().stream()
//                .map(m -> MessageDTO.builder()
//                        .id(m.getId())
//                        .conversationId(m.getConversationId()) // THÊM DÒNG NÀY
//                        .content(m.getContent())
//                        .senderEmail(m.getSenderEmail())
//                        .createdAt(m.getCreatedAt())
//                        .build())
//                .collect(Collectors.toList());
//
//        return ChatResponse.builder()
//                .messages(dtos)
//                .hasNext(messageSlice.hasNext())
//                .build();
//    }
//    @Transactional
//    public Conversation getOrCreateConversation(Long p1, Long p2) {
//        // Luôn sử dụng hàm findFirst để an toàn tuyệt đối
//        return conversationRepository.findFirstByUserIdAndMentorId(p1, p2)
//                .orElseGet(() -> {
//                    Conversation newConv = Conversation.builder()
//                            .userId(p1)
//                            .mentorId(p2)
//                            .createdAt(LocalDateTime.now())
//                            .build();
//                    return conversationRepository.save(newConv);
//                });
//    }

@Service
@RequiredArgsConstructor
public class ChatService {

    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;

    public MessageDTO saveMessage(MessageDTO dto) {
        Message message = Message.builder()
                .conversationId(dto.getConversationId())
                .senderEmail(dto.getSenderEmail())
                .content(dto.getContent())
                .createdAt(LocalDateTime.now())
                .build();
        Message saved = messageRepository.save(message);
        dto.setId(saved.getId());
        dto.setCreatedAt(saved.getCreatedAt());
        return dto;
    }

    public ChatResponse getMessageHistory(Long conversationId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Slice<Message> slice = messageRepository.findByConversationIdOrderByCreatedAtDesc(conversationId, pageable);

        List<MessageDTO> dtos = slice.getContent().stream()
                .map(m -> MessageDTO.builder()
                        .id(m.getId())
                        .conversationId(m.getConversationId())
                        .content(m.getContent())
                        .senderEmail(m.getSenderEmail())
                        .createdAt(m.getCreatedAt())
                        .build())
                .collect(Collectors.toList());

        return ChatResponse.builder()
                .messages(dtos)
                .hasNext(slice.hasNext())
                .build();
    }

    @Transactional
    public Conversation getOrCreateConversation(Long p1, Long p2) {
        return conversationRepository.findFirstByUserIdAndMentorId(p1, p2)
                .orElseGet(() -> conversationRepository.save(
                        Conversation.builder()
                                .userId(p1)
                                .mentorId(p2)
                                .createdAt(LocalDateTime.now())
                                .build()
                ));
    }


//    @Transactional
//    public Conversation getOrCreateConversation(String userEmail, String mentorEmail) {
//        if (userEmail.equalsIgnoreCase(mentorEmail)) {
//            throw new RuntimeException("Không thể chat với chính mình");
//        }
//
//        User user = userRepository.findByEmail(userEmail)
//                .orElseThrow(() -> new RuntimeException("User not found: " + userEmail));
//        User mentor = userRepository.findByEmail(mentorEmail)
//                .orElseThrow(() -> new RuntimeException("Mentor not found: " + mentorEmail));
//
//        // Luôn lấy min/max ID để đảm bảo 1 conversation duy nhất cho cặp
//        Long userId = Math.min(user.getId(), mentor.getId());
//        Long mentorId = Math.max(user.getId(), mentor.getId());
//
//        // Tìm conversation đã có
//        Conversation conv = conversationRepository.findFirstByUserIdAndMentorId(userId, mentorId)
//                .orElseGet(() -> {
//                    Conversation newConv = new Conversation();
//                    newConv.setUserId(userId);
//                    newConv.setMentorId(mentorId);
//                    newConv.setCreatedAt(LocalDateTime.now());
//                    Conversation saved = conversationRepository.save(newConv);
//                    System.out.println("🆕 Created conversation: " + saved.getId() + " for users " + userId + " & " + mentorId);
//                    return saved;
//                });
//
//        System.out.println("🔹 Using conversation: " + conv.getId() + " for users " + userId + " & " + mentorId);
//        return conv;
//    }
}