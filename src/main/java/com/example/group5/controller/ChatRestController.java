package com.example.group5.controller;

import com.example.group5.dto.*;
import com.example.group5.entity.Conversation;
import com.example.group5.entity.User;
import com.example.group5.repositpry.ConversationRepository;
import com.example.group5.repositpry.UserRepository;
import com.example.group5.service.ChatService;
import com.example.group5.service.OnlineUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;


//@RestController
//@RequestMapping("/api/chat")
//@RequiredArgsConstructor
//public class ChatRestController {
//    private final ChatService chatService;
//    private final UserRepository userRepository;
//    private final OnlineUserService onlineService;
//    private final ConversationRepository conversationRepository;
//    @GetMapping("/history/{conversationId}")
//    public ResponseEntity<ChatResponse> getHistory(
//            @PathVariable Long conversationId,
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "20") int size) {
//        return ResponseEntity.ok(chatService.getMessageHistory(conversationId, page, size));
//    }
//
//    @PostMapping("/conversation")
//    public ResponseEntity<?> getConversation(@RequestParam String mentorEmail, java.security.Principal principal) {
//        if (principal == null) return ResponseEntity.status(401).body("Unauthorized");
//
//        var currentUser = userRepository.findByEmail(principal.getName())
//                .orElseThrow(() -> new RuntimeException("Current user not found: " + principal.getName()));
//
//        var otherUser = userRepository.findByEmail(mentorEmail)
//                .orElseThrow(() -> new RuntimeException("Target user not found: " + mentorEmail));
//
//        Long p1 = Math.min(currentUser.getId(), otherUser.getId());
//        Long p2 = Math.max(currentUser.getId(), otherUser.getId());
//
//        return ResponseEntity.ok(chatService.getOrCreateConversation(p1, p2));
//    }


@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatRestController {

    private final ChatService chatService;
    private final UserRepository userRepository;
    private final ConversationRepository conversationRepository;

    @GetMapping("/history/{conversationId}")
    public ResponseEntity<ChatResponse> getHistory(@PathVariable Long conversationId,
                                                   @RequestParam(defaultValue = "0") int page,
                                                   @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(chatService.getMessageHistory(conversationId, page, size));
    }

//    @PostMapping("/conversation")
//    public ResponseEntity<?> getConversation(@RequestParam String otherEmail, java.security.Principal principal) {
//        if (principal == null) return ResponseEntity.status(401).body("Unauthorized");
//
//        User currentUser = userRepository.findByEmail(principal.getName())
//                .orElseThrow(() -> new RuntimeException("Current user not found"));
//        User otherUser = userRepository.findByEmail(otherEmail)
//                .orElseThrow(() -> new RuntimeException("Other user not found"));
//
//        // min/max ID để đảm bảo 1 conversation duy nhất cho cặp
//        Long p1 = Math.min(currentUser.getId(), otherUser.getId());
//        Long p2 = Math.max(currentUser.getId(), otherUser.getId());
//
//        Conversation conv = chatService.getOrCreateConversation(p1, p2);
//        return ResponseEntity.ok(conv);
//    }


    @PostMapping("/conversation")
    public ResponseEntity<?> getConversation(@RequestBody ConversationRequestDTO req, Principal principal) {
        if (principal == null) return ResponseEntity.status(401).body("Unauthorized");

        // currentUser lấy từ Principal
        User currentUser = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new RuntimeException("Current user not found"));

        // targetUser lấy từ mentorId trong body
        User otherUser = userRepository.findById(req.getMentorId())
                .orElseThrow(() -> new RuntimeException("Other user not found"));

        Long p1 = Math.min(currentUser.getId(), otherUser.getId());
        Long p2 = Math.max(currentUser.getId(), otherUser.getId());

        Conversation conv = chatService.getOrCreateConversation(p1, p2);
        return ResponseEntity.ok(conv);
    }
}

//    @PostMapping("/conversation")
//    public ResponseEntity<?> getConversation(@RequestParam String mentorEmail, java.security.Principal principal) {
//        if (principal == null) return ResponseEntity.status(401).body("Unauthorized");
//        Conversation conv = chatService.getOrCreateConversation(principal.getName(), mentorEmail);
//        return ResponseEntity.ok(conv);
//    }

//    @GetMapping("/online")
//    public ResponseEntity<?> getOnlineUsers() {
//        return ResponseEntity.ok(onlineService.getAllOnlineUsers());
//    }
//    @GetMapping("/contacts")
//    public ResponseEntity<List<UserDTO>> getChatContacts(@AuthenticationPrincipal Jwt jwt) {
//        String currentEmail = jwt.getClaimAsString("sub");
//        User currentUser = userRepository.findByEmail(currentEmail)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        List<UserDTO> contacts;
//
//        if (currentUser.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("MENTOR"))) {
//            // mentor: lấy tất cả user đã từng chat
//            contacts = conversationRepository.findUsersByMentorId(currentUser.getId()).stream()
//                    .map(u -> new UserDTO(u.getEmail(), u.getFirstName() + " " + u.getLastName(), u.getAvatar()))
//                    .collect(Collectors.toList());
//        } else {
//            // user: lấy tất cả mentors
//            contacts = userRepository.findAll().stream()
//                    .filter(u -> u.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("MENTOR")))
//                    .map(u -> new UserDTO(u.getEmail(), u.getFirstName() + " " + u.getLastName(), u.getAvatar()))
//                    .collect(Collectors.toList());
//        }
//
//        return ResponseEntity.ok(contacts);
//    }



//}