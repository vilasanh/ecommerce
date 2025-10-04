package com.sanh.ecommerce.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Document(collection = "payments")
public class Payment {
    @Id
    private String id;
    private String orderId;
    private  String userId;
    private String userName;
    private BigDecimal amount;
    private String paymentMethod; //QR,CASH,CREDIT_CARD
    private LocalDateTime paidAt;


}
