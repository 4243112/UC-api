package com.example.ucapi.exception;

public class NotCommentOwnerException extends RuntimeException {
    public NotCommentOwnerException() {
        super("自分のコメント以外は削除できません");
    }
}
