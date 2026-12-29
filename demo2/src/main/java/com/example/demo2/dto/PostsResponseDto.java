package com.example.demo2.dto;

import com.example.demo2.domain.Posts;

public record PostsResponseDto(Long id, String title, String content, String author, boolean mine) {
    public static PostsResponseDto from(Posts posts, String clientToken) {
        return new PostsResponseDto(posts.id(), posts.title(), posts.content(),
                posts.user().name(),                         // 연결된 회원의 이름
                posts.clientToken().equals(clientToken));
    }
}