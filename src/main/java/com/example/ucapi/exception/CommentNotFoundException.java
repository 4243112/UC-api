package com.example.ucapi.exception;

public class CommentNotFoundException extends RuntimeException {
    public CommentNotFoundException(Integer commentId) {
        super("コメントが見つかりません: " + commentId);
    }
}
