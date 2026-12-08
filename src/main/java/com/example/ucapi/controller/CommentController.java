package com.example.ucapi.controller;

import com.example.ucapi.dto.Comment;
import com.example.ucapi.dto.CommentRequest;
import com.example.ucapi.security.CustomUserDetails;
import com.example.ucapi.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    // ある投稿のコメント一覧(ログイン不要。GET /api/posts/** は SecurityConfig で許可済み)
    @GetMapping("/api/posts/{postId}/comments")
    public List<Comment> list(@PathVariable Integer postId) {
        return commentService.findByPostId(postId);
    }

    // コメントする(ログイン必須)
    @PostMapping("/api/posts/{postId}/comments")
    @ResponseStatus(HttpStatus.CREATED)
    public Comment create(@AuthenticationPrincipal CustomUserDetails user,
                          @PathVariable Integer postId,
                          @Valid @RequestBody CommentRequest req) {
        return commentService.create(user.getUserId(), postId, req);
    }

    // コメントを削除(ログイン必須・本人のみ)
    @DeleteMapping("/api/comments/{commentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal CustomUserDetails user,
                       @PathVariable Integer commentId) {
        commentService.delete(user.getUserId(), commentId);
    }
}
