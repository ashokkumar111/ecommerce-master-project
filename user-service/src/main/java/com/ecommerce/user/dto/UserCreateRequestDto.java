package com.ecommerce.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserCreateRequestDto {
    @NotBlank(message = "Name Required")
    private String name;
    @Email(message = "Valid email required")
    @NotBlank(message = "email required")
    private String email;
    @NotBlank(message = "Password required")
    @Size(min = 6,message = "Password must be at least 6 characters")
    private String password;
    @NotBlank(message = "phone is required")
    private String phone;
}
