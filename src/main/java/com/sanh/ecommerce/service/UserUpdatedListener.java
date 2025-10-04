package com.sanh.ecommerce.service;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.sanh.ecommerce.models.UserUpdatedEvent;

@Component
public class UserUpdatedListener {
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleUserUpdatedEvent(UserUpdatedEvent event) {
      System.out.println("----------------------------------------------------------------");
      System.out.println("Event received: User "+event.getUserId()+" was wpdated");

      if(!event.getOldUsername().equals(event.getNewUsername())){
        System.out.println("Username changed from " + event.getOldUsername() + " to " + event.getNewUsername());
      }
       if (!event.getOldEmail().equals(event.getNewEmail())) {
            System.out.println("Email: '" + event.getOldEmail() + "' -> '" + event.getNewEmail() + "'");
        }

        System.out.println("----------------------------------------------------------------");
    }
}
