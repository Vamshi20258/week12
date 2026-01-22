package com.example.notification.kafka;

import com.example.notification.dto.PaymentEvent;
import com.example.notification.service.EmailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    private final EmailService emailService;

    public NotificationConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(
            topics = {"payment-success", "payment-failed"},
            groupId = "notification-group"
    )
    public void notifyUser(PaymentEvent event) {

        System.out.println("🔔 Notification received for Order " + event.getOrderId());
        emailService.sendEmail(event);
    }
}
