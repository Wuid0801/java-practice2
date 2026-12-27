package com.example.demo2.exception;

public class PostForbiddenException extends RuntimeException {
    public PostForbiddenException() {
        super("글쓴이만 수정하거나 삭제할 수 있습니다.");
    }
}
