package com.example.inventory.kafka;

import com.example.inventory.dto.OrderEvent;
import com.example.inventory.model.Inventory;
import com.example.inventory.repository.InventoryRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    private final InventoryRepository inventoryRepository;
    private final InventoryProducer inventoryProducer;

    public InventoryConsumer(
            InventoryRepository inventoryRepository,
            InventoryProducer inventoryProducer
    ) {
        this.inventoryRepository = inventoryRepository;
        this.inventoryProducer = inventoryProducer;
    }

    @KafkaListener(
            topics = "order-created",
            groupId = "inventory-group"
    )
    public void consume(OrderEvent event) {

        System.out.println("📦 Inventory received order: " + event.getOrderId());

        Inventory inventory = inventoryRepository
                .findByProduct(event.getProduct())
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + event.getProduct())
                );

        if (inventory.getQuantity() < event.getQuantity()) {
            System.out.println("❌ Inventory insufficient for order: " + event.getOrderId());

            event.setStatus("INVENTORY_REJECTED");
            inventoryProducer.sendInventoryRejected(event);
            return;
        }

        // reduce stock
        inventory.setQuantity(
                inventory.getQuantity() - event.getQuantity()
        );
        inventoryRepository.save(inventory);

        System.out.println("✅ Inventory reserved for order: " + event.getOrderId());

        event.setStatus("INVENTORY_APPROVED");
        inventoryProducer.sendInventoryApproved(event);
    }
}
