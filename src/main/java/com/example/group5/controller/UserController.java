package com.example.group5.controller;

import com.example.group5.dto.UserCreationRequest;
import com.example.group5.entity.User;
import com.example.group5.repositpry.UserRepository;
import com.example.group5.service.UserDetailServiceCustomizer;
import com.example.group5.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    @PostMapping
    public void createUser(@RequestBody UserCreationRequest request)
    {
        userService.createUser(request);
    }

    @GetMapping
    public ResponseEntity<?> getUsers(@RequestParam(defaultValue = "false") boolean excludeSelf,
                                      @AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getSubject(); // email từ token
        List<User> users;
        if (excludeSelf) {
            users = userRepository.findByEmailNot(email);
        } else {
            users = userRepository.findAll();
        }

        List<Map<String, Object>> result = users.stream()
                .map(u -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", u.getId());
                    map.put("email", u.getEmail());
                    map.put("firstName", u.getFirstName() != null ? u.getFirstName() : "");
                    map.put("lastName", u.getLastName() != null ? u.getLastName() : "");
                    map.put("avatar", u.getAvatar() != null ? u.getAvatar() : "");
                    return map;
                })
                .toList();

        return ResponseEntity.ok(Map.of("content", result));
    }

}
