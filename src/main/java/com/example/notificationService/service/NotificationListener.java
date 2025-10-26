package com.example.notificationService.service;

import com.example.notificationService.dto.NotificationRequest;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    @Autowired
    private NotificationService notificationService;

    public static final String QUEUE_NAME = "notification_queue";

    @RabbitListener(queues = QUEUE_NAME)
    public void receiveNotification(NotificationRequest request) {
        System.out.println("Received notification message for event: " + request.getEventType());
        notificationService.processNotification(request);
    }
}