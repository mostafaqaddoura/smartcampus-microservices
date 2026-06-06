package com.iug.smartcampus.notificationservice.service;

import com.iug.smartcampus.notificationservice.model.Notification;
import jakarta.persistence.*;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/** JPA Repository for Notification */
@Repository
interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipientIdOrderBySentAtDesc(String recipientId);
    List<Notification> findByRecipientIdAndRead(String recipientId, boolean read);
    List<Notification> findByType(String type);
}

/**
 * Business logic for sending and managing campus notifications.
 */
@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public List<Notification> getNotificationsForRecipient(String recipientId) {
        return notificationRepository.findByRecipientIdOrderBySentAtDesc(recipientId);
    }

    public List<Notification> getUnreadNotifications(String recipientId) {
        return notificationRepository.findByRecipientIdAndRead(recipientId, false);
    }

    public Notification sendNotification(Notification notification) {
        Notification saved = notificationRepository.save(notification);
        // In a real system, this would trigger email/SMS via messaging broker (RabbitMQ/Kafka)
        System.out.println("[NOTIFICATION SENT] To: " + notification.getRecipientId()
            + " | Type: " + notification.getType()
            + " | Title: " + notification.getTitle());
        return saved;
    }

    public Notification markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Notification not found: " + id));
        notification.setRead(true);
        return notificationRepository.save(notification);
    }

    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
