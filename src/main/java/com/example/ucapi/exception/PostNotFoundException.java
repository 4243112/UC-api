package com.example.ucapi.exception;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(Integer postId) {
        super("投稿が見つかりません: " + postId);
    }
}
