package com.sanh.ecommerce.dto.request;

import lombok.Data;



@Data
public class ProductRequest {
    private String name;
    private String description;
 //   private  int quantityOnHand;// update quantity on hand by purchase order
   // private BigDecimal price; //in fact ,  need to update by use moving average price
    private String category;
    private String imageUrl;
}
