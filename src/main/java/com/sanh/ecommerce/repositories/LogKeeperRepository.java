package com.sanh.ecommerce.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sanh.ecommerce.models.LogKeeper;

public interface LogKeeperRepository extends MongoRepository<LogKeeper, String> {
    
}
