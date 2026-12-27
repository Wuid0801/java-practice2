package com.example.demo2.service;

import com.example.demo2.domain.Posts;
import com.example.demo2.dto.PostsRequestDto;
import com.example.demo2.dto.PostsResponseDto;
import com.example.demo2.exception.PostForbiddenException;
import com.example.demo2.exception.PostNotFoundException;
import com.example.demo2.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PostService {
    private final Map<String, Posts> store = new ConcurrentHashMap<>();

    public PostsResponseDto create(PostsRequestDto req, String clientToken) {
        String id = UUID.randomUUID().toString();
        Posts posts = new Posts(id, req.title(), req.content(), clientToken);
        store.put(id, posts);
        return PostsResponseDto.from(posts, clientToken);
    }
    public List<PostsResponseDto> findAll(String clientToken) {
        System.out.println("요청 처리 객체: " + this.hashCode());
        return store.values().stream().map(post -> PostsResponseDto.from(post, clientToken)).toList();
    }

    // store에서 특정 데이터 찾기
    public PostsResponseDto findOne(String id, String clientToken) {
        Posts post = store.get(id);
        if(post == null) throw new PostNotFoundException(id);
        return PostsResponseDto.from(post, clientToken);
    }

    // 업데이트
    public PostsResponseDto update(String id, PostsRequestDto req, String clientToken){
        Posts post = store.get(id);
        if (post == null) throw new PostNotFoundException(id);
        if (!post.clientToken().equals(clientToken)) throw new PostForbiddenException();
        Posts updated = new Posts(id, req.title(), req.content(), post.clientToken());
        store.put(id, updated);
        return PostsResponseDto.from(updated, clientToken);
    }

    //삭제
    public void delete(String id, String clientToken){
        Posts post = store.get(id);                                                       // 꺼내기
        if (post == null) throw new PostNotFoundException(id);                            // 없으면 404
        if (!post.clientToken().equals(clientToken)) throw new PostForbiddenException();  // 남의 글이면 403
        store.remove(id);
    }
}
