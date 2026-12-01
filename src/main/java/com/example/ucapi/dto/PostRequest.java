package com.example.ucapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

// 投稿の作成・編集で受け取る JSON
@Data
public class PostRequest {
    @NotBlank @Size(max = 100)
    private String title;
    @NotBlank @Size(max = 2000)
    private String content;
}
