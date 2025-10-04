package com.sanh.ecommerce.repositories;

import com.sanh.ecommerce.models.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order, String> {
}
