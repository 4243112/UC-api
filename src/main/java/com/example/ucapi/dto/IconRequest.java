package com.example.ucapi.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class IconRequest {
    @Size(max = 200000, message = "画像が大きすぎます")
    @Pattern(regexp = "^data:image/(png|jpeg|gif|webp);base64,[A-Za-z0-9+/=]+$", message = "画像の形式が正しくありません")
    private String icon;
}