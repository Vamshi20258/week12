package com.example.payment.kafka;

import com.example.payment.dto.InventoryEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public PaymentProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendPaymentSuccess(InventoryEvent event) {
        event.setStatus("PAYMENT_SUCCESS");
        kafkaTemplate.send("payment-success", event);
        System.out.println("✅ Payment success event sent");
    }

    public void sendPaymentFailed(InventoryEvent event) {
        event.setStatus("PAYMENT_FAILED");
        kafkaTemplate.send("payment-failed", event);
        System.out.println("❌ Payment failed event sent");
    }
}
