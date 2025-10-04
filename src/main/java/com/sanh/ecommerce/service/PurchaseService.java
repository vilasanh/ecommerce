package com.sanh.ecommerce.service;

import com.sanh.ecommerce.dto.request.PurchaseRequest;
import com.sanh.ecommerce.models.Product;
import com.sanh.ecommerce.models.Purchase;
import com.sanh.ecommerce.repositories.PurchaseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;
    private final ProductService productService;

    public PurchaseService(PurchaseRepository purchaseRepository, ProductService productService) {
        this.purchaseRepository = purchaseRepository;
        this.productService = productService;
    }
    public Purchase createPurchase(PurchaseRequest purchaseRequest, Product product){
        Purchase purchase = new Purchase();
        purchase.setProductId(product.getId());
        purchase.setProductName(product.getName());
        purchase.setQuantity(purchaseRequest.getQuantity());
        purchase.setPrice(purchaseRequest.getPrice());
        purchase.setBuyDate(LocalDateTime.now());

        //update product quantity and price before save
       productService.updateProductStock(product.getId(), purchaseRequest.getPrice(), purchaseRequest.getQuantity());

        return purchaseRepository.save(purchase);
    }
    public List<Purchase> getAllPurchase(){
        return purchaseRepository.findAll();
    }
    public Purchase getPurchaseById(String id){
        return purchaseRepository.findById(id).orElseThrow(()->new RuntimeException("Purchase not found"));
    }
    public List<Purchase>findByPurchaseNameContainingIgnoreCase(String name){
        return purchaseRepository.findByProductNameContainingIgnoreCase(name);
    }

}
