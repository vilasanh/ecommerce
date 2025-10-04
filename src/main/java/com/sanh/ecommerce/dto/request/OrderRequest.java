package com.sanh.ecommerce.dto.request;


import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderRequest {
    private String userId;
    private List<OrderItem> orderItems;

    @Data
    public static class OrderItem {
        private String productId;
        private String productName;
        private int quantity;
        private BigDecimal price;


    }
}
