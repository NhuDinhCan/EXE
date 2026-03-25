package com.example.group5.controller;

import com.example.group5.dto.*;
import com.example.group5.service.AuthenticationService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<SignInResponse>> login(
            @RequestBody SignInRequest request) {

        SignInResponse response = authenticationService.login(request);

        return ResponseEntity.ok(
                ApiResponse.<SignInResponse>builder()
                        .code(200)
                        .message("Login success")
                        .result(response)
                        .build()
        );
    }

    @PostMapping("/logout")
    public void logout(@RequestHeader("Authorization") String token) {
        try {
            authenticationService.logout(token.replace("Bearer ", ""));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/refresh")
    public RefreshTokenResponse refreshToken(@RequestBody RefreshTokenRequest request) throws ParseException {
        return authenticationService.refreshToken(request);
    }



}
