package com.sanh.ecommerce.repositories;

import com.sanh.ecommerce.models.OrderItem;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderItemRepository extends MongoRepository<List<OrderItem>, String> {
}
