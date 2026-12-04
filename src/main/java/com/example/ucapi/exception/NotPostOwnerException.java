package com.example.ucapi.exception;

public class NotPostOwnerException extends RuntimeException {
    public NotPostOwnerException() {
        super("自分の投稿以外は編集・削除できません");
    }
}
