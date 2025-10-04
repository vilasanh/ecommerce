package com.sanh.ecommerce.controller;

import com.sanh.ecommerce.dto.request.OrderRequest;
import com.sanh.ecommerce.models.Order;
import com.sanh.ecommerce.service.OrderService;
import jakarta.validation.Valid;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(@Valid  @RequestBody OrderRequest orderRequest) {
        
        return orderService.createOrder(orderRequest);
    }
}
