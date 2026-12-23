package com.example.demo2.service;

import com.example.demo2.domain.Posts;
import com.example.demo2.dto.PostsRequestDto;
import com.example.demo2.dto.PostsResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PostService {
    private final Map<String, Posts> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong();

    public PostsResponseDto create(PostsRequestDto req, String clientToken) {
        String id = UUID.randomUUID().toString();
        Posts posts = new Posts(id, req.title(), req.content(), clientToken);
        store.put(id, posts);
        return PostsResponseDto.from(posts);
    }
    public List<PostsResponseDto> findAll() {
        System.out.println("요청 처리 객체: " + this.hashCode());
        return store.values().stream().map(PostsResponseDto::from).toList();
    }
}
