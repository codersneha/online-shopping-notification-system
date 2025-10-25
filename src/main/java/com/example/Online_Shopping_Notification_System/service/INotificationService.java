package com.example.Online_Shopping_Notification_System.service;

import com.example.Online_Shopping_Notification_System.model.Customer;

public interface INotificationService {
    void sendNotification(String email, String body);
}
