package com.example.notificationService.service;


import com.example.notificationService.dto.NotificationRequest;
import com.example.notificationService.model.Notification;
import com.example.notificationService.model.NotificationStatus;
import com.example.notificationService.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;


    public void processNotification(NotificationRequest request) {
        Notification notification = new Notification();
        notification.setEventType(request.getEventType());
        notification.setTaskId(request.getTaskId());
        notification.setMessage(request.getMessage());

        try {
            notification.setStatus(NotificationStatus.SENT);
        } catch (Exception e) {
            // Log the exception
            System.err.println("Failed to send notification: " + e.getMessage());
            notification.setStatus(NotificationStatus.FAILED);
        }

        notificationRepository.save(notification);
    }

}
