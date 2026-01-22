package com.example.inventory.service;

import com.example.inventory.model.Inventory;
import com.example.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public void reduceStock(String product, int quantity) {

        Inventory inventory = repository.findByProduct(product)
                .orElse(new Inventory(product, 0));

        inventory.setQuantity(inventory.getQuantity() - quantity);
        repository.save(inventory);
    }
}
