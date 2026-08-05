package com.breakingcode.backend.service.impl;

import com.breakingcode.backend.exception.BadRequestException;
import com.breakingcode.backend.exception.TooManyRequestsException;
import com.breakingcode.backend.service.EmailService;
import com.breakingcode.backend.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final String OTP_KEY_PREFIX = "auth:signup:otp:";
    private static final String SEND_LIMIT_KEY_PREFIX = "auth:signup:otp-send:";
    private static final String VERIFY_LIMIT_KEY_PREFIX = "auth:signup:otp-verify:";

    private final StringRedisTemplate redisTemplate;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Value("${auth.otp.expiry:1m}")
    private Duration otpExpiry;

    @Value("${auth.otp.send-limit:3}")
    private long sendLimit;

    @Value("${auth.otp.send-window:1m}")
    private Duration sendWindow;

    @Value("${auth.otp.verify-limit:5}")
    private long verifyLimit;

    @Value("${auth.otp.verify-window:1m}")
    private Duration verifyWindow;

    @Override
    public void sendSignupOtp(String email) {
        String normalizedEmail = normalize(email);
        enforceLimit(SEND_LIMIT_KEY_PREFIX + emailKey(normalizedEmail), sendLimit, sendWindow,
                "Too many OTP requests. Please try again later.");

        String otp = "%06d".formatted(SECURE_RANDOM.nextInt(1_000_000));
        redisTemplate.opsForValue().set(OTP_KEY_PREFIX + emailKey(normalizedEmail), passwordEncoder.encode(otp), otpExpiry);
        emailService.sendOtpEmail(normalizedEmail, otp);
    }

    @Override
    public void verifySignupOtp(String email, String otp) {
        String normalizedEmail = normalize(email);
        enforceLimit(VERIFY_LIMIT_KEY_PREFIX + emailKey(normalizedEmail), verifyLimit, verifyWindow,
                "Too many invalid OTP attempts. Please request a new OTP or try again later.");

        String storedHash = redisTemplate.opsForValue().get(OTP_KEY_PREFIX + emailKey(normalizedEmail));
        if (storedHash == null) {
            throw new BadRequestException("OTP has expired or was not requested. Please request a new OTP.");
        }
        if (!passwordEncoder.matches(otp, storedHash)) {
            throw new BadRequestException("Invalid OTP");
        }
    }

    @Override
    public void consumeSignupOtp(String email) {
        redisTemplate.delete(OTP_KEY_PREFIX + emailKey(normalize(email)));
    }

    private void enforceLimit(String key, long limit, Duration window, String message) {
        Long count = redisTemplate.opsForValue().increment(key);
        if (count != null && count == 1) {
            redisTemplate.expire(key, window);
        }
        if (count != null && count > limit) {
            Long seconds = redisTemplate.getExpire(key);
            throw new TooManyRequestsException(message, seconds != null && seconds > 0 ? seconds : window.toSeconds());
        }
    }

    private String normalize(String email) {
        return email.trim().toLowerCase();
    }

    private String emailKey(String email) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(email.getBytes(StandardCharsets.UTF_8));
    }
}
