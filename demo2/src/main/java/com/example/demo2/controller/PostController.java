package com.example.demo2.controller;

import com.example.demo2.dto.PostsRequestDto;
import com.example.demo2.dto.PostsResponseDto;
import com.example.demo2.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        System.out.println("com.example.demo2.controller.PostController 생성됨");
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<PostsResponseDto> create(
            @RequestHeader("X-Client-Token") String clientToken,
            @Valid @RequestBody PostsRequestDto req) {
        PostsResponseDto post = postService.create(req, clientToken);
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }

    @GetMapping
    public List<PostsResponseDto> findAll(@RequestHeader(value = "X-Client-Token", required = false) String clientToken) {
        return postService.findAll(clientToken);
    }

    @GetMapping("/{id}")
    public PostsResponseDto findOne(
            @PathVariable String id,                                                          // 받는 값 1
            @RequestHeader(value = "X-Client-Token", required = false) String clientToken) {  // 받는 값 2
        return postService.findOne(id, clientToken);
    }

    @PutMapping("/{id}")
    public PostsResponseDto update(@PathVariable String id, @Valid @RequestBody PostsRequestDto req, @RequestHeader("X-Client-Token") String clientToken) {
        return postService.update(id, req, clientToken);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id,  @RequestHeader("X-Client-Token") String clientToken) {
        postService.delete(id, clientToken);                       // 1. 지우기 (없으면 여기서 예외 → 404)
        return ResponseEntity.noContent().build();
    }
}
