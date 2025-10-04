package com.sanh.ecommerce.controller;

import com.sanh.ecommerce.dto.request.PaymentRequest;
import com.sanh.ecommerce.models.Order;
import com.sanh.ecommerce.models.Payment;
import com.sanh.ecommerce.models.User;
import com.sanh.ecommerce.service.OrderService;
import com.sanh.ecommerce.service.PaymentService;

import com.sanh.ecommerce.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;
    private final OrderService orderService;
    ;
    private final UserService userService;

    public PaymentController(PaymentService paymentService, OrderService orderService, UserService userService) {
        this.paymentService = paymentService;
        this.orderService = orderService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<?> createPayment(@PathVariable String orderId,
                                           @Valid @RequestBody PaymentRequest paymentRequest,
                                           @RequestParam String userId) {
        Order order = orderService.getOrderById(orderId);
        User user = userService.getUserById(userId);
        Payment payment = paymentService.createPayment(paymentRequest, order, user);
        return ResponseEntity.ok(payment);

    }

}
