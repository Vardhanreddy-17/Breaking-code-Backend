package com.breakingcode.backend.service;

import com.breakingcode.backend.dto.request.LoginRequest;
import com.breakingcode.backend.dto.request.RefreshTokenRequest;
import com.breakingcode.backend.dto.request.SignupRequest;
import com.breakingcode.backend.dto.response.AuthResponse;

public interface AuthenticationService {

    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(RefreshTokenRequest request);
}