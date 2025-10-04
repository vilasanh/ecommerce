package com.sanh.ecommerce.models;

import lombok.Data;
import lombok.EqualsAndHashCode;

import org.springframework.data.annotation.Id;
import org.springframework.data.domain.AbstractAggregateRoot;
import org.springframework.data.mongodb.core.mapping.Document;

import com.sanh.ecommerce.models.events.ProductUpdatedEvent;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Document(collection = "products")
public class Product extends AbstractAggregateRoot<Product> {
    @Id
    private String id;
    private String name;
    private String description;
    private int quantityOnHand;
    private BigDecimal price;
    private String category;
    private String imageUrl;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void updateProductDetails(Product newData){
        String oldName = this.name;
        String oldDescription = this.description;
        String oldCategory = this.category;
        String oldImageUrl = this.imageUrl;

        this.name = newData.getName();
        this.description = newData.getDescription();
        this.quantityOnHand = newData.getQuantityOnHand();
        this.price = newData.getPrice();
        this.category = newData.getCategory();
        this.imageUrl = newData.getImageUrl();
        this.updatedAt = LocalDateTime.now();

        // Register event
        registerEvent(new ProductUpdatedEvent(
            this.id,
             oldName,
              this.name,
               oldDescription,
                this.description,
                 oldCategory,
                  this.category,
                   oldImageUrl,
                    this.imageUrl,
                     this.updatedAt));

    }

}
