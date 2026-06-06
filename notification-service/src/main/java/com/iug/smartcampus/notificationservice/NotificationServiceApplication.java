package com.iug.smartcampus.notificationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SmartCampus Notification Service
 * Sends and stores campus notifications (enrollment confirmations, announcements, alerts).
 * Runs on port 8083.
 */
@SpringBootApplication
public class NotificationServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
    }
}
