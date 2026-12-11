package com.example.ucapi.controller;

import com.example.ucapi.dto.Post;
import com.example.ucapi.dto.PostRequest;
import com.example.ucapi.security.CustomUserDetails;
import com.example.ucapi.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    // 一覧(ログイン不要)。?keyword=xxx を付けると検索
    @GetMapping
    public List<Post> list(@RequestParam(required = false) String keyword) {
        return postService.findAll(keyword);
    }

    // 1件取得(ログイン不要)
    @GetMapping("/{id}")
    public Post get(@PathVariable Integer id) {
        return postService.findById(id);
    }

    // 投稿(ログイン必須)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Post create(@AuthenticationPrincipal CustomUserDetails user,
                       @Valid @RequestBody PostRequest req) {
        return postService.create(user.getUserId(), req);
    }

    // 編集(ログイン必須・本人のみ)
    @PutMapping("/{id}")
    public Post update(@AuthenticationPrincipal CustomUserDetails user,
                       @PathVariable Integer id,
                       @Valid @RequestBody PostRequest req) {
        return postService.update(user.getUserId(), id, req);
    }

    // 削除(ログイン必須・本人のみ)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal CustomUserDetails user,
                       @PathVariable Integer id) {
        postService.delete(user.getUserId(), id);
    }
}
