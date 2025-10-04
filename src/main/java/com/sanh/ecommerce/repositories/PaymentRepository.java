package com.sanh.ecommerce.repositories;

import com.sanh.ecommerce.models.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PaymentRepository extends MongoRepository<Payment, String> {

    List<Payment> findByUserName(String username);
}
