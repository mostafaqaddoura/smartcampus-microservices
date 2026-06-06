package com.iug.smartcampus.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SmartCampus API Gateway
 *
 * Acts as the single entry point for all client requests.
 * Routes traffic to the appropriate microservice based on path prefix:
 *   /api/users/**       -> user-service:8081
 *   /api/courses/**     -> course-service:8082
 *   /api/enrollments/** -> course-service:8082
 *   /api/notifications/**-> notification-service:8083
 *
 * Runs on port 8080.
 */
@SpringBootApplication
public class ApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
