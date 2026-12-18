package com.example.ucapi.controller;

import com.example.ucapi.dto.LoginRequest;
import com.example.ucapi.dto.LoginResponse;
import com.example.ucapi.dto.MeResponse;
import com.example.ucapi.dto.RegisterRequest;
import com.example.ucapi.security.CustomUserDetails;
import com.example.ucapi.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody RegisterRequest req) {
        authService.register(req.getUsername(), req.getPassword());
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest req) {
        return authService.login(req.getUsername(), req.getPassword());
    }

    // トークンの動作確認用:ログイン中のユーザーを返す(トークンなしだと401)
    @GetMapping("/me")
    public MeResponse me(@AuthenticationPrincipal CustomUserDetails user) {
        return new MeResponse(user.getUserId(), user.getUsername(), user.getIcon());
    }
}
