package com.example.group5.service;

import com.example.group5.dto.RefreshTokenRequest;
import com.example.group5.dto.RefreshTokenResponse;
import com.example.group5.dto.SignInRequest;
import com.example.group5.dto.SignInResponse;
import com.example.group5.entity.InvalidtedToken;
import com.example.group5.entity.User;
import com.example.group5.repositpry.InvalidtedTokenRepository;
import com.example.group5.repositpry.UserRepository;
import com.nimbusds.jwt.SignedJWT;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.Date;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final InvalidtedTokenRepository invalidtedTokenRepository;
    private final UserRepository userRepository;

    public SignInResponse login(SignInRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        User user = (User) authentication.getPrincipal();

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return SignInResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public void logout(String accessToken) throws ParseException {
        SignedJWT signedJWT = SignedJWT.parse(accessToken);
        InvalidtedToken invalidtedToken = InvalidtedToken.builder()
                .id(signedJWT.getJWTClaimsSet().getJWTID())
                .token(accessToken)
                .expirationTime(signedJWT.getJWTClaimsSet().getExpirationTime())
                .build();
        invalidtedTokenRepository.save(invalidtedToken);
        log.info("Logout successfully");
    }

    public RefreshTokenResponse refreshToken(RefreshTokenRequest request) throws ParseException {
        if(StringUtils.isBlank(request.getRefreshToken()))
            throw new RuntimeException("Token cannot be blank");

        SignedJWT signedJWT = SignedJWT.parse(request.getRefreshToken());

        if(signedJWT.getJWTClaimsSet().getExpirationTime().before(new Date()))
            throw new RuntimeException("Token expired time");

        Optional<InvalidtedToken> invalidtedToken = invalidtedTokenRepository.findById(signedJWT.getJWTClaimsSet().getJWTID());
        if(invalidtedToken.isPresent())
            throw new RuntimeException("Token expired time");

        String email = signedJWT.getJWTClaimsSet().getSubject();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String accessToken = jwtService.generateAccessToken(user);

        return RefreshTokenResponse.builder()
                .accessToken(accessToken)
                .build();
    }
}
