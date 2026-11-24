package com.example.ucapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank @Size(max = 50)
    private String username;
    @NotBlank @Size(min = 4)
    private String password;
}