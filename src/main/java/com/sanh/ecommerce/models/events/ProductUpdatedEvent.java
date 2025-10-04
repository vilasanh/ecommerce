package com.sanh.ecommerce.models.events;


import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Document(collection = "product_logs")
@AllArgsConstructor
@NoArgsConstructor
public class ProductUpdatedEvent {
    @Id
    private String id;

    private  String productId;

    private  String oldName;
    private  String oldDescription;
    private  String oldCategory;
    private  String oldImageUrl;

    private  String newName;
    private  String newDescription;
    private  String newCategory;
    private  String newImageUrl;

    private  LocalDateTime updatedAt;

    public ProductUpdatedEvent(String productId, String oldName, String newName, String oldDescription, String newDescription, String oldCategory, String newCategory, String oldImageUrl, String newImageUrl, LocalDateTime updatedAt) {
        this.productId = productId;
        this.oldName = oldName;
        this.newName = newName;
        this.oldDescription = oldDescription;
        this.newDescription = newDescription;
        this.oldCategory = oldCategory;
        this.newCategory = newCategory;
        this.oldImageUrl = oldImageUrl;
        this.newImageUrl = newImageUrl;
        this.updatedAt = updatedAt;
    }
  

    
}
