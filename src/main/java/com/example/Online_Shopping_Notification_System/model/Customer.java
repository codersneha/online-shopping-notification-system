package com.example.Online_Shopping_Notification_System.model;

import com.example.Online_Shopping_Notification_System.service.INotificationService;
import lombok.*;

@Getter
@Setter
@RequiredArgsConstructor
@EqualsAndHashCode
@Builder
@AllArgsConstructor
public class Customer implements IObserver {
    private int id;
    private String name;
    private String email;

    private final INotificationService notification;


    @Override
    public void display(String message) {
        notification.sendNotification(email, message);

    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
