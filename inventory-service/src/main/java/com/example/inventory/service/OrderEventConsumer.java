package com.example.inventory.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OrderEventConsumer {

    private final InventoryService inventoryService;

    public OrderEventConsumer(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @KafkaListener(topics = "order-created", groupId = "inventory-group")
    public void consumeOrder(Map<String, Object> event) {

        String product = (String) event.get("product");
        Integer quantity = (Integer) event.get("quantity");

        inventoryService.reduceStock(product, quantity);

        System.out.println("Inventory updated for product: " + product);
    }
}
