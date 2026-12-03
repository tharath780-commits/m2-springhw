package kh.edu.istad.m2testapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(

        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 32)
        String username,

        @NotBlank(message = "Email is required")
        @Email(message = "dak email ah poy")
        String email

) {}
