package com.sanh.ecommerce.models.events;


import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.sanh.ecommerce.repositories.ProductUpdatedEventRepo;


@Component
public class GlobalEventListener {
    private final ProductUpdatedEventRepo productUpdatedEventRepo;
    public GlobalEventListener(ProductUpdatedEventRepo productUpdatedEventRepo) {
        this.productUpdatedEventRepo = productUpdatedEventRepo;
    }
    // 1. จัดการ UserUpdatedEvent
    // ใช้ @TransactionalEventListener เพื่อรับประกันว่า DB ได้รับการอัปเดตแล้ว
  /*   @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleUserUpdate(UserUpdatedEvent event) {
        System.out.println("------------------------------------");
        System.out.println("USER AUDIT: User ID " + event.getUserId() + 
                           " changed name to " + event.getNewUsername());
         Logic สำหรับ User: เช่น ส่ง Notification, บันทึก Log เฉพาะ User
        System.out.println("------------------------------------");
    }*/

    // 2. จัดการ ProductStockUpdatedEvent
    // ใช้ @EventListener ธรรมดา (ทำงานใน Thread เดียวกัน, โดยไม่ต้องผูกกับ Transaction)
   @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleProductStockUpdate(ProductUpdatedEvent event) {
        System.out.println("------------------------------------");
        System.out.println("product name changed from " + event.getOldName() + " to " + event.getNewName());
        
        System.out.println("------------------------------------");

         // Logic สำหรับ Product: เช่น ตรวจสอบ Stock, โทรหา Supplier, ส่ง Notification, บันทึก Log เฉพาะ Product

         ProductUpdatedEvent update = new ProductUpdatedEvent();
         
         update.setId(event.getId());
         update.setOldName(event.getOldName());
         update.setNewName(event.getNewName());
         update.setOldDescription(event.getOldDescription());
         update.setNewDescription(event.getNewDescription());
         update.setOldCategory(event.getOldCategory());
         update.setNewCategory(event.getNewCategory());
         update.setOldImageUrl(event.getOldImageUrl());
         update.setNewImageUrl(event.getNewImageUrl());
         update.setUpdatedAt(event.getUpdatedAt());
        
         productUpdatedEventRepo.save(update);
    }
    
}
