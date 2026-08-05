package com.breakingcode.backend.service.impl;

import com.breakingcode.backend.exception.BadRequestException;
import com.breakingcode.backend.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    @Async
    @Override
    public void sendOtpEmail(String email, String otp) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
            helper.setFrom(from);
            helper.setTo(email);
            helper.setSubject("Verify your email — BreakingCode");
            helper.setText("""
                    <div style="font-family:Arial,sans-serif;max-width:600px;margin:0 auto;padding:24px;background:#161D29;color:#F1F2FF;border-radius:12px">
                      <h2 style="color:#FFD60A">Email Verification</h2>
                      <p>Your one-time password is:</p>
                      <div style="background:#2C333F;padding:24px;border-radius:8px;text-align:center;margin:20px 0">
                        <span style="font-size:36px;font-weight:bold;letter-spacing:12px;color:#FFD60A">%s</span>
                      </div>
                      <p style="color:#AFB2BF">Valid for 5 minutes. Do not share this code.</p>
                    </div>
                    """.formatted(otp), true);
            mailSender.send(message);
        } catch (MessagingException | RuntimeException ex) {
            throw new BadRequestException("Unable to send OTP email. Please try again later.");
        }
    }
}
