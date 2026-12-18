package com.example.ucapi.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Post {
    private Integer postId;
    private Integer userId;
    private String username;      // 投稿者名(users テーブルと JOIN して取得)
    private String userIcon;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
