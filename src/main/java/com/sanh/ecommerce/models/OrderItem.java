package com.sanh.ecommerce.models;

import jakarta.validation.constraints.Min;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Data
@Document(collection = "order_items")
public class OrderItem {
    @Id
    private String id;
    private String productId;
    private String productName;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;
    @Min(value = 1, message = "Price must be at least 0")
    private BigDecimal price;
}
