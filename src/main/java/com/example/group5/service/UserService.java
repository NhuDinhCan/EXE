package com.example.group5.service;

import com.example.group5.dto.UserCreationRequest;
import com.example.group5.dto.UserCreationResponse;
import com.example.group5.entity.Role;
import com.example.group5.entity.User;
import com.example.group5.entity.UserHashRole;
import com.example.group5.repositpry.RoleRepository;
import com.example.group5.repositpry.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserCreationResponse createUser(UserCreationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email existed");
        }

        User user = User.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .birthday(request.getBirthday())
                .address(request.getAddress())
                .build();

        Role role = roleRepository.findByName("MENTOR")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        user.setUserHasRoles(List.of(
                UserHashRole.builder()
                        .user(user)
                        .role(role)
                        .build()
        ));

        userRepository.save(user);

        return UserCreationResponse.builder()
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .build();
    }

}
