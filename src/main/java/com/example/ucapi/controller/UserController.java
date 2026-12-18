package com.example.ucapi.controller;

import com.example.ucapi.dto.IconRequest;
import com.example.ucapi.dto.LoginResponse;
import com.example.ucapi.dto.Post;
import com.example.ucapi.dto.UsernameRequest;
import com.example.ucapi.security.CustomUserDetails;
import com.example.ucapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// マイページ用の API(すべてログイン必須)
@RestController
@RequestMapping("/api/users/me")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    // 自分の投稿一覧
    @GetMapping("/posts")
    public List<Post> myPosts(@AuthenticationPrincipal CustomUserDetails user) {
        return userService.findMyPosts(user.getUserId());
    }

    // 名前の変更 → 新しいトークンを返す
    @PutMapping("/username")
    public LoginResponse changeUsername(@AuthenticationPrincipal CustomUserDetails user,
                                        @Valid @RequestBody UsernameRequest req) {
        return userService.changeUsername(user.getUserId(), user.getUsername(), req.getUsername());
    }

    // アイコン画像の変更
    @PutMapping("/icon")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changeIcon(@AuthenticationPrincipal CustomUserDetails user,
                           @Valid @RequestBody IconRequest req) {
        userService.changeIcon(user.getUserId(), req.getIcon());
    }
}