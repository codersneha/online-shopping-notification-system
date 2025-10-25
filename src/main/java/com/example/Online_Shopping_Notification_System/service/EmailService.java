package com.example.Online_Shopping_Notification_System.service;

import com.example.Online_Shopping_Notification_System.model.Customer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;


@Slf4j
@Service("emailService")
@RequiredArgsConstructor
public class EmailService implements INotificationService {

    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String fromEmailAddress;


    @Async
    @Override
    public void sendNotification(String email, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmailAddress);
        message.setTo(email);
        message.setSubject("Shopping Platform Update");
        message.setText(body);

        javaMailSender.send(message);
        System.out.println("Mail sent successfully!");

    }
}

