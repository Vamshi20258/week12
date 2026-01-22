package com.example.payment.service;
import com.example.payment.model.Payment;
import com.example.payment.repository.PaymentRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentRepository repo;
    public PaymentService(PaymentRepository repo){this.repo=repo;}

    @KafkaListener(topics = "inventory-confirmed", groupId = "payment-group")
    public void consume(String orderId) {

        Payment payment = new Payment();
        payment.setOrderInfo(orderId);
        payment.setStatus("PAYMENT_SUCCESS");

        repo.save(payment);

        System.out.println("💰 Payment done for Order " + orderId);
    }

}
