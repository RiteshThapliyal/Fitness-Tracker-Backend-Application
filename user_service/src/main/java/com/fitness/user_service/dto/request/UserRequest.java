package com.fitness.user_service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {
    @NotBlank(message = "First Name is Required")
    private String firstName;

    @NotBlank(message = "Last Name is Required")
    private String lastName;

    @NotBlank(message = "Email is Required")
    @Email(message = "Please Provide a valid Email")
    private String email;

    @NotBlank(message = "Password is Required")
    @Size(min = 6, message = "Password must contain at least 6 characters")
    private String password;
}