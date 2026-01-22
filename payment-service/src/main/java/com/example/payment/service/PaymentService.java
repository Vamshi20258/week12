package com.example.payment.service;

import com.example.payment.dto.PaymentEvent;
import com.example.payment.kafka.PaymentProducer;
import com.example.payment.model.Payment;
import com.example.payment.repository.PaymentRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository repository;
    private final PaymentProducer producer;

    public PaymentService(PaymentRepository repository, PaymentProducer producer) {
        this.repository = repository;
        this.producer = producer;
    }

    @KafkaListener(
            topics = "inventory-approved",
            groupId = "payment-group"
    )
    public void processPayment(PaymentEvent event) {

        System.out.println("💳 Processing payment for order " + event.getOrderId());

        Payment payment = new Payment();
        payment.setOrderId(event.getOrderId());
        payment.setStatus("PAYMENT_SUCCESS");
        repository.save(payment);

        producer.sendPaymentSuccess(event);
    }
}
