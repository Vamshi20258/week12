package com.example.payment.kafka;

import com.example.payment.dto.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentProducer {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public PaymentProducer(KafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendPaymentSuccess(PaymentEvent event) {
        event.setStatus("PAYMENT_SUCCESS");
        kafkaTemplate.send("payment-success", event);
        System.out.println("💰 PAYMENT SUCCESS EVENT SENT");
    }

    public void sendPaymentFailed(PaymentEvent event) {
        event.setStatus("PAYMENT_FAILED");
        kafkaTemplate.send("payment-failed", event);
        System.out.println("❌ PAYMENT FAILED EVENT SENT");
    }
}

