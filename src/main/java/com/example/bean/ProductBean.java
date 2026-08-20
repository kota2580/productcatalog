package com.example.bean;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ProductBean {

    private Integer productId;
    
    @NotBlank(message="Product Name should not be blank")
    private String productName;
    @NotNull(message="Category is required")
    private String category;
    @Positive(message="Price must be greather than 0")
    private Double price;
    @Min(value=0,message="Quantity cannot be negative")
    private Integer quantity;

    // No-argument constructor
    public ProductBean() {
    }

    // Parameterized constructor
    public ProductBean(Integer productId, String productName, String category,
                       Double price, Integer quantity) {
    	System.out.println("\n\nPRODUCT BEAN CONSTRUCTOR\n\n");
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and Setters

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
 
    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ProductBean{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}