package com.sanh.ecommerce.service;

import com.sanh.ecommerce.dto.request.PaymentRequest;
import com.sanh.ecommerce.models.Order;
import com.sanh.ecommerce.models.Payment;
import com.sanh.ecommerce.models.User;
import com.sanh.ecommerce.repositories.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderService orderService;

    public PaymentService(PaymentRepository paymentRepository, OrderService orderService) {
        this.paymentRepository = paymentRepository;
        this.orderService = orderService;
    }

    public Payment createPayment(PaymentRequest paymentRequest, Order order, User user) {
        Payment payment = new Payment();
        payment.setOrderId(order.getId());
        payment.setUserId(user.getId());
        payment.setUserName(user.getUsername());
        payment.setAmount(order.getTotal());
        payment.setPaymentMethod(paymentRequest.getPaymentMethod());// request from frontend
        payment.setPaidAt(LocalDateTime.now());

        //set staus to order
        orderService.updateOrderStatus(order.getId(),"PAID");

        return paymentRepository.save(payment);
    }

}
