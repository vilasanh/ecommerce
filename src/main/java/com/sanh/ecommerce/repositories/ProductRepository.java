package com.sanh.ecommerce.repositories;

import com.sanh.ecommerce.models.Product;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findProductByCategory(String category);
}
