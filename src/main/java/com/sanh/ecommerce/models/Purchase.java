package com.sanh.ecommerce.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Purchase {
    @Id
    private String id;
    private  String productId;
    private  String productName;
    private int quantity;
    private BigDecimal price;
    private LocalDateTime buyDate;
}
