# =============================================================
# User Service Dockerfile - Multi-Stage Build
# Stage 1: Build the JAR using Maven
# Stage 2: Run the JAR using a lightweight JRE image
# =============================================================

# --- Stage 1: Build ---
FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /build

# Copy Maven wrapper and POM files first (for layer caching)
COPY pom.xml .
COPY ../pom.xml ../pom.xml

# Copy source code
COPY src ./src

# Build the JAR (skip tests for faster Docker build)
RUN apk add --no-cache maven \
    && mvn clean package -DskipTests

# --- Stage 2: Run ---
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Add a non-root user for security
RUN addgroup -S spring && adduser -S spring -G spring

# Copy the built JAR from the builder stage
COPY --from=builder /build/target/*.jar app.jar

# Change ownership to the non-root user
RUN chown spring:spring app.jar
USER spring

# Expose the service port
EXPOSE 8081

# Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
