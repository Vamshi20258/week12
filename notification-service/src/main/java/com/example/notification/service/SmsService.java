package com.example.notification.service;

import com.example.notification.dto.PaymentEvent;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    public void sendSms(PaymentEvent event) {
        System.out.println(
                "📱 SMS SENT | Order: " + event.getOrderId() +
                        " | Status: " + event.getStatus()
        );
    }
}
