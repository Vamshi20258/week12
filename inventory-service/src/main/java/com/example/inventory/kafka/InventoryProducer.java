package com.example.inventory.kafka;

import com.example.inventory.dto.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public InventoryProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Inventory approved → send to payment service
     */
    public void sendInventoryApproved(OrderEvent event) {
        event.setStatus("INVENTORY_APPROVED");

        kafkaTemplate.send(
                "inventory-approved",
                event.getOrderId().toString(),
                event
        );

        System.out.println("📤 Sent INVENTORY_APPROVED for order: " + event.getOrderId());
    }

    /**
     * Inventory rejected → rollback order
     */
    public void sendInventoryRejected(OrderEvent event) {
        event.setStatus("INVENTORY_REJECTED");

        kafkaTemplate.send(
                "inventory-rejected",
                event.getOrderId().toString(),
                event
        );

        System.out.println("📤 Sent INVENTORY_REJECTED for order: " + event.getOrderId());
    }
}
