package com.example.inventory.model;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String product;

    @Column(nullable = false)
    private Integer quantity;

    // ✅ REQUIRED: no-args constructor
    public Inventory() {}

    public Inventory(String product, Integer quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // getters & setters
    public Long getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
