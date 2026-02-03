package com.MahBookStore.backend.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {
    private Double amount;
    private String stripeId;
}
