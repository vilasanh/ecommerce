package com.sanh.ecommerce.repositories;

import com.sanh.ecommerce.models.Purchase;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PurchaseRepository extends MongoRepository<Purchase,String> {
    List<Purchase>findByProductNameContainingIgnoreCase(String name);
}
