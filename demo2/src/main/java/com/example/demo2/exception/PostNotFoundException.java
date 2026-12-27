package com.example.demo2.exception;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(String id) {
        super("게시글을 찾을 수 없습니다. id=" + id);
    }

}
