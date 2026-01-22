package com.example.notification_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    @KafkaListener(
            topics = "inventory-confirmed",
            groupId = "notification-group"
    )
    public void notify(String orderId) {
        System.out.println("📧 Notification sent for Order ID: " + orderId);
    }
}

