package com.sanh.ecommerce.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequest {
    private String orderId;
    private String userId;
    private BigDecimal amount;
    private String paymentMethod; //QR,CASH,CREDIT_CARD
}
