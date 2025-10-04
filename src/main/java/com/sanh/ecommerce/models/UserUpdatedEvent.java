package com.sanh.ecommerce.models;

import lombok.Data;

@Data
public class UserUpdatedEvent {
    private final String userId;

    private final String oldUsername;
    private final String oldEmail;

    private final String newEmail;
    private final String newUsername;

    public UserUpdatedEvent(String userId, String oldUsername, String newUsername, String oldEmail, String newEmail) {
        this.userId = userId;
        this.oldUsername = oldUsername;
        this.newUsername = newUsername;
        this.oldEmail = oldEmail;
        this.newEmail = newEmail;
    }

}
