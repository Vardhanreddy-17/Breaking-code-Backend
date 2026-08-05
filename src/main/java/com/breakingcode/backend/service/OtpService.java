package com.breakingcode.backend.service;

public interface OtpService {

    void sendSignupOtp(String email);

    void verifySignupOtp(String email, String otp);

    void consumeSignupOtp(String email);
}
