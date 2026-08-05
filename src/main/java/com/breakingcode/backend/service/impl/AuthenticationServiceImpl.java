package com.breakingcode.backend.service.impl;

import com.breakingcode.backend.dto.request.LoginRequest;
import com.breakingcode.backend.dto.request.RefreshTokenRequest;
import com.breakingcode.backend.dto.request.SignupRequest;
import com.breakingcode.backend.dto.response.AuthResponse;
import com.breakingcode.backend.entity.User;
import com.breakingcode.backend.enums.Role;
import com.breakingcode.backend.exception.EmailAlreadyExistsException;
import com.breakingcode.backend.exception.UnauthorizedException;
import com.breakingcode.backend.repository.UserRepository;
import com.breakingcode.backend.service.AuthenticationService;
import com.breakingcode.backend.service.JwtService;
import com.breakingcode.backend.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final OtpService otpService;

    @Override
    public void sendSignupOtp(String email) {
        if (userRepository.existsByEmail(email.trim().toLowerCase())) {
            throw new EmailAlreadyExistsException("Email already registered");
        }
        otpService.sendSignupOtp(email);
    }


    @Override
    public AuthResponse signup(SignupRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already registered");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .enabled(true)
                .build();

        userRepository.save(user);

        return buildAuthResponse(user);
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UnauthorizedException("Invalid email or password"));

        return buildAuthResponse(user);
    }

    @Override
    public AuthResponse refreshToken(RefreshTokenRequest request) {

        String email = jwtService.extractUsername(request.getRefreshToken());

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UnauthorizedException("User not found"));

        if (!jwtService.isTokenValid(request.getRefreshToken(), user)) {
            throw new UnauthorizedException("Invalid refresh token");
        }

        return AuthResponse.builder()
                .accessToken(jwtService.generateAccessToken(user))
                .refreshToken(request.getRefreshToken())
                .tokenType("Bearer")
                .build();
    }

    private AuthResponse buildAuthResponse(User user) {

        return AuthResponse.builder()
                .accessToken(jwtService.generateAccessToken(user))
                .refreshToken(jwtService.generateRefreshToken(user))
                .tokenType("Bearer")
                .build();
    }
}