package com.sanh.ecommerce.models;

import java.time.LocalDateTime;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Document(collection = "log_keeper")
@NoArgsConstructor
@AllArgsConstructor
public class LogKeeper {
    @Id
    private String id;
    private String userId;
    private String username;
    private String activityType;
    private String description;
    private LocalDateTime timestamp;
    
}
