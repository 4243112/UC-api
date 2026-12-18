package com.example.ucapi.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Comment {
    private Integer commentId;
    private Integer postId;
    private Integer userId;
    private String username;      // コメントした人の名前(users と JOIN)
    private String userIcon;
    private String content;
    private LocalDateTime createdAt;
}
