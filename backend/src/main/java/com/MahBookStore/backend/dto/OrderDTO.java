package com.MahBookStore.backend.dto;

import java.time.LocalDateTime;

public class OrderDTO {

    private Long id;
    private Double amount;
    private String stripeId;
    private LocalDateTime orderDate;

    public OrderDTO() {
    }

    public OrderDTO(Long id, Double amount, String stripeId, LocalDateTime orderDate) {
        this.id = id;
        this.amount = amount;
        this.stripeId = stripeId;
        this.orderDate = orderDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setStripeId(String stripeId) {
        this.stripeId = stripeId;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    // getters
    public Long getId() { return id; }
    public Double getAmount() { return amount; }
    public String getStripeId() { return stripeId; }
    public LocalDateTime getOrderDate() { return orderDate; }
}

// package com.MahBookStore.backend.dto;

// import lombok.Data;
// import java.time.LocalDateTime;

// @Data
// public class OrderDTO {
//     private Long orderId;
//     private Double totalAmount;
//     private String status;
//     private LocalDateTime orderDate;
// }
