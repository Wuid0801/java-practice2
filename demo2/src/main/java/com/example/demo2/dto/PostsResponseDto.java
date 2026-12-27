package com.example.demo2.dto;

import com.example.demo2.domain.Posts;

public record PostsResponseDto(String id, String title, String content, boolean mine ) {
    public static PostsResponseDto from(Posts posts, String clientToken) {
        return new PostsResponseDto(posts.id(), posts.title(), posts.content(), posts.clientToken().equals(clientToken));
    }
}
