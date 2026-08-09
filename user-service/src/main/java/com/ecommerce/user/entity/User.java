package com.ecommerce.user.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    private String phone;
    private String roles;
    private Instant createdAt;
    private Instant updatedAt;
    /**Why use Instant instead of Date?,
      because it is Immutable,Thread-safe,More precise (supports nanoseconds)**/


    @PrePersist     /**Called automatically before INSERT.**/
    public void prePersist() {
        createdAt = Instant.now();
        updatedAt = createdAt;
    }

    @PreUpdate       /**Called automatically before UPDATE**/
    public void preUpdate() {
        updatedAt = Instant.now();

    }

}
