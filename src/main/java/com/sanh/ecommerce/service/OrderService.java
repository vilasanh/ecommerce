package com.sanh.ecommerce.service;

import com.sanh.ecommerce.dto.request.OrderRequest;
import com.sanh.ecommerce.models.Order;
import com.sanh.ecommerce.models.OrderItem;
import com.sanh.ecommerce.repositories.OrderItemRepository;
import com.sanh.ecommerce.repositories.OrderRepository;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;




@Service
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
    }

    public Order createOrder(OrderRequest orderRequest) {
        Order order = new Order();
       
        order.setUserId(orderRequest.getUserId()); // need to get from user implement later

        List<OrderItem>items = orderRequest.getOrderItems().stream().map(orderItem->{
            OrderItem item = new OrderItem();
            
            
            
            item.setProductId(orderItem.getProductId());//get from product implement later
            item.setProductName(orderItem.getProductName());//get from product implement later
            item.setPrice(orderItem.getPrice());
            item.setQuantity(orderItem.getQuantity());
            return item;
        }).toList();
        order.setItems(items);
       // orderItemRepository.save(items);
        

        //calculate total price
        BigDecimal total= items.stream()
                .map(i->i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotal(total);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("PENDING");
        return orderRepository.save(order);

    }
    public Order updateOrderStatus(String orderId, String status) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
    }
   

}
