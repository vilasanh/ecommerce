package com.sanh.ecommerce.service;

import com.sanh.ecommerce.dto.request.ProductRequest;
import com.sanh.ecommerce.models.Product;
import com.sanh.ecommerce.repositories.ProductRepository;




import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service

public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(ProductRequest productRequest) {
        Product product = new Product();
   

        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setQuantityOnHand(0); //need to update by purchase order
        product.setPrice(BigDecimal.valueOf(0)); // need to update by purchase order
        product.setCategory(productRequest.getCategory());
        product.setImageUrl(productRequest.getImageUrl());
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

       

        return productRepository.save(product);
    }
    public Product updateProductStock(String productId,BigDecimal newPrice, int quantityChange){
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));

        int oldQuantity = product.getQuantityOnHand();
        int newTotalQuantity = oldQuantity + quantityChange;

        if (newTotalQuantity<=0) {
            product.setQuantityOnHand(0);
            product.setPrice(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN));
            
        }else if(product.getPrice().compareTo(BigDecimal.ZERO)==0){
            //if product has no price before,just set new one
            product.setQuantityOnHand(newTotalQuantity);
            product.setPrice(newPrice.setScale(2,RoundingMode.HALF_EVEN));

        }else{
            //Weighted average
            BigDecimal totoValue = product.getPrice().multiply(BigDecimal.valueOf(oldQuantity))
                .add(newPrice.multiply(BigDecimal.valueOf(quantityChange)));
            BigDecimal averagePrice = totoValue.divide(BigDecimal.valueOf(newTotalQuantity),2,RoundingMode.HALF_EVEN);

            product.setQuantityOnHand(newTotalQuantity);
            product.setPrice(averagePrice);
        }
        product.setUpdatedAt(LocalDateTime.now());

        return productRepository.save(product);
     
    }
    public Product getProductById(String id){
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }
    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }
    public List<Product> getProductsByCategory(String category){
        return productRepository.findProductByCategory(category);
    }
    @Transactional
    public Product updateProductDetails(String productId, ProductRequest productRequest){
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existingProduct.setName(productRequest.getName());
        existingProduct.setDescription(productRequest.getDescription());
        existingProduct.setCategory(productRequest.getCategory());
        existingProduct.setImageUrl(productRequest.getImageUrl());    
        existingProduct.setUpdatedAt(LocalDateTime.now());
        existingProduct.updateProductDetails(existingProduct);//event
        return productRepository.save(existingProduct);
    }
    public void deleteProduct(String productId){
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(existingProduct);
    }
}
