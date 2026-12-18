package com.example.ucapi.controller;

import com.example.ucapi.dto.ToneRequest;
import com.example.ucapi.dto.ToneResponse;
import com.example.ucapi.service.ToneService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ToneController {
    private final ToneService toneService;

    // 文章を指定の言葉遣いに変換する(ログイン必須。SecurityConfig の anyRequest().authenticated() で守られる)
    @PostMapping("/api/tone")
    public ToneResponse convert(@Valid @RequestBody ToneRequest req) {
        return toneService.convert(req.getText(), req.getTone());
    }
}