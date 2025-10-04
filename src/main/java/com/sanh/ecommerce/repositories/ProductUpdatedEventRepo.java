package com.sanh.ecommerce.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;


import com.sanh.ecommerce.models.events.ProductUpdatedEvent;

public interface ProductUpdatedEventRepo extends MongoRepository<ProductUpdatedEvent, String> {
    
}
