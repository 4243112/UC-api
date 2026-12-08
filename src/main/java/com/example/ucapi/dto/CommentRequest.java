package com.example.ucapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

// コメント投稿で受け取る JSON
@Data
public class CommentRequest {
    @NotBlank @Size(max = 500)
    private String content;
}
