package com.example.order.kafka;

import com.example.order.dto.PaymentEvent;
import com.example.order.model.Order;
import com.example.order.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentSuccessConsumer {

    private final OrderRepository orderRepository;

    public PaymentSuccessConsumer(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @KafkaListener(
            topics = "payment-success",
            groupId = "order-payment-group",
            containerFactory = "paymentKafkaListenerFactory"
    )
    public void consume(PaymentEvent event) {

        System.out.println("🎉 Payment success for order: " + event.getOrderId());

        Order order = orderRepository.findById(event.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus("COMPLETED");
        orderRepository.save(order);

        System.out.println("✅ Order COMPLETED: " + order.getId());
    }
}
