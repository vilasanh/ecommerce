package com.sanh.ecommerce.controller;

import com.sanh.ecommerce.dto.request.ProductRequest;
import com.sanh.ecommerce.models.Product;
import com.sanh.ecommerce.service.ProductService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @PostMapping
    public ResponseEntity<?>  createProduct(@Valid @RequestBody ProductRequest productRequest) {
      try {
          productService.createProduct(productRequest);
          return ResponseEntity.ok("Product created successfully");
      }catch (Exception e){
          return ResponseEntity.badRequest().body(e.getMessage());
      }
    }
    @GetMapping("/getByCategory/{category}")//this method is OK
    public ResponseEntity<List<?>> getProductsByCategory(@PathVariable String category){
        try {
            List<?> products = productService.getProductsByCategory(category);
            return ResponseEntity.ok(products);
        }catch (Exception e){
            return ResponseEntity.badRequest().body(List.of("No products found in this category"));
        }
    }
    @GetMapping("/all")
    public ResponseEntity<List<?>> getAllProducts(){
        try {
            List<?> products = productService.getAllProduct();
            return ResponseEntity.ok(products);
        }catch (Exception e){
            return ResponseEntity.badRequest().body(List.of("No products found"));
        }
    }
    @PutMapping("/updateProductDetails/{productId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> updateProductDetails(@PathVariable String productId, @Valid @RequestBody ProductRequest productRequest) {
        
        Product updateProductDetails = productService.updateProductDetails(productId, productRequest);
        return ResponseEntity.ok(updateProductDetails); 
    }
    @DeleteMapping("/delete/{productId}")
    @PreAuthorize("hasAuthority('ADMIN')")  
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {
        try {
            productService.deleteProduct(productId);
            return ResponseEntity.ok("Product deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



}
