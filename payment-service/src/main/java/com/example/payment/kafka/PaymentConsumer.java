package com.example.payment.kafka;

import com.example.payment.dto.InventoryEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentConsumer {

    private final PaymentProducer producer;

    public PaymentConsumer(PaymentProducer producer) {
        this.producer = producer;
    }

    @KafkaListener(
            topics = "inventory-approved",
            groupId = "payment-group"
    )
    public void consume(InventoryEvent event) {

        System.out.println("💳 Payment processing for order: " + event.getOrderId());

        // Simulate payment success
        boolean paymentSuccess = true;

        if (paymentSuccess) {
            producer.sendPaymentSuccess(event);
        } else {
            producer.sendPaymentFailed(event);
        }
    }
}
