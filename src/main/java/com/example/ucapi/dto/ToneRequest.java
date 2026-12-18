package com.example.ucapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

// 言葉遣い変換で受け取る JSON  { "text": "...", "tone": "kansai" }
@Data
public class ToneRequest {
    @NotBlank @Size(max = 2000)
    private String text;

    @NotBlank
    private String tone;
}