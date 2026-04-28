package com.example.hizlisepet.DTOs;

public final class ProductSaveRequest {
    private final String name;
    private final int quantity;
    private final double price;

    public ProductSaveRequest(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
}
