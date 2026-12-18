package com.example.ucapi.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class User {
    private Integer userId;
    private String username;
    private String password;
    private String icon;
    private LocalDateTime createdAt;
}