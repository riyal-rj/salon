package com.dev.microservice.salon.userService.domain.entities;

import com.dev.microservice.salon.userService.domain.enums.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @NotBlank(message="Full name is required")
    private String fullName;

    @Column(nullable = false , unique = true)
    @NotBlank(message="Username is required")
    private String userName;

    @Column(nullable = false , unique = true)
    @NotBlank(message="Email is required")
    @Email(message = "Provide a valid email address")
    private String emailId;

    private String phoneNo;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private UserRole role = UserRole.CUSTOMER;


    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
