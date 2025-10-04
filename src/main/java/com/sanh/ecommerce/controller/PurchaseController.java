package com.sanh.ecommerce.controller;

import com.sanh.ecommerce.dto.request.PurchaseRequest;
import com.sanh.ecommerce.models.Product;
import com.sanh.ecommerce.models.Purchase;
import com.sanh.ecommerce.service.ProductService;
import com.sanh.ecommerce.service.PurchaseService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {
    private final PurchaseService purchaseService;
    private final ProductService productService;

    public PurchaseController(PurchaseService purchaseService, ProductService productService) {
        this.purchaseService = purchaseService;
        this.productService = productService;
    }
    @PostMapping
    public ResponseEntity<?>createPurchase(@Valid @RequestBody PurchaseRequest purchaseRequest){
        try {
            Product product = productService.getProductById(purchaseRequest.getProductId());
            Purchase purchase = purchaseService.createPurchase(purchaseRequest, product);
            return new ResponseEntity<>(purchase, HttpStatus.CREATED);
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @GetMapping
    public ResponseEntity<List<Purchase>> getAllPurchases(){
        return new ResponseEntity<>(purchaseService.getAllPurchase(), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getPurchaseById(@PathVariable String id){
        try {
            Purchase purchase = purchaseService.getPurchaseById(id);
            return new ResponseEntity<>(purchase, HttpStatus.OK);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
