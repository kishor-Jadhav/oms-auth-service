package com.hotel.auth_service.Services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class UserEmailService {
    private final JavaMailSender mailSender;
    private final String fromAddress;

    public UserEmailService(
            JavaMailSender mailSender,
            @Value("${app.mail.from:${spring.mail.username}}") String fromAddress) {
        this.mailSender = mailSender;
        this.fromAddress = fromAddress;
    }

    public void sendRegistrationPassword(String recipient, String username, String password) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(recipient);
        message.setSubject("Your account has been created");
        message.setText("Hello " + username + ",\n\n"
                + "Your account has been created.\n"
                + "Username: " + username + "\n"
                + "Temporary password: " + password + "\n\n"
                + "Please change this password after your first login.");

        mailSender.send(message);
    }
}