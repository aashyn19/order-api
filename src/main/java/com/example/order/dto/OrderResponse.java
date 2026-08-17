package com.example.order.dto;

public class OrderResponse {

    private String customerName;
    private String productName;
    private Double originalTotal;
    private Double discount;
    private Double finalTotal;

    public OrderResponse(String customerName,
                         String productName,
                         Double originalTotal,
                         Double discount,
                         Double finalTotal) {

        this.customerName = customerName;
        this.productName = productName;
        this.originalTotal = originalTotal;
        this.discount = discount;
        this.finalTotal = finalTotal;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProductName() {
        return productName;
    }

    public Double getOriginalTotal() {
        return originalTotal;
    }

    public Double getDiscount() {
        return discount;
    }

    public Double getFinalTotal() {
        return finalTotal;
    }
}