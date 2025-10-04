package com.sanh.ecommerce.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PurchaseRequest {
    private String productId;

    private int quantity;
    private BigDecimal price;
}
