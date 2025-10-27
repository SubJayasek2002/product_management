package com.example.productmanagement.dto;

import jakarta.validation.constraints.*;

public class ProductDTO {
    @NotBlank(message = "Product name cannot be blank")
    private String productName;

    @NotBlank(message = "Category cannot be blank")
    private String category;

    @Min(value = 1, message = "Price must be at least 1")
    private double price;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    public ProductDTO() {}

    public ProductDTO(String productName, String category, double price, int quantity) {
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and Setters
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

}
