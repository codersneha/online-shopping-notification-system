package com.example.Online_Shopping_Notification_System;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class OnlineShoppingNotificationSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineShoppingNotificationSystemApplication.class, args);
	}

}

