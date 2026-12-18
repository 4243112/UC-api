package com.example.ucapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// 言葉遣い変換の結果。converted が false なら AI が使えず、元の文をそのまま返している
@Data
@AllArgsConstructor
public class ToneResponse {
    private String text;
    private boolean converted;
}