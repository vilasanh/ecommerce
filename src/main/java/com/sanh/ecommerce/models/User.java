package com.sanh.ecommerce.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.domain.AbstractAggregateRoot;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = true)
@Document(collection = "users")
public class User  extends AbstractAggregateRoot<User> {
    @Id
    private String id;
    @NotBlank(message = "Username is required")
    private String username;
    @Email(message = "Email is not valid")
    private String email;
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    @NotBlank(message = "Role is required")
    private Set<String> roles = new HashSet<>();
    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;

    public void updateDetails(User newData){
        String oldUsername = this.username;
        String oldEmail = this.email;

        this.username = newData.getUsername();
        this.email = newData.getEmail();
        this.password = newData.getPassword();
        this.roles = newData.getRoles();

        registerEvent(new UserUpdatedEvent(
            this.id, oldUsername,oldEmail, this.email, this.username));
    }


}
