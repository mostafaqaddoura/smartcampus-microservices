package com.iug.smartcampus.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SmartCampus User Service
 * Responsible for managing all user accounts (students and admins).
 * Runs independently as a standalone microservice on port 8081.
 */
@SpringBootApplication
public class UserServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}
