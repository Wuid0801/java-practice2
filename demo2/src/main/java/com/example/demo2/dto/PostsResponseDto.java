package com.example.demo2.dto;

import com.example.demo2.domain.Posts;

public record PostsResponseDto(String id, String title, String content) {
    public static PostsResponseDto from(Posts posts) {
        return new PostsResponseDto(posts.id(), posts.title(), posts.content());
    }
}
