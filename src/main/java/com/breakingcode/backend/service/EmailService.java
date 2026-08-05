package com.breakingcode.backend.service;

public interface EmailService {

    void sendOtpEmail(String email, String otp);
}
