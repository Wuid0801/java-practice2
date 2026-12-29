package com.example.demo2.service;

import com.example.demo2.domain.Posts;
import com.example.demo2.domain.User;
import com.example.demo2.dto.PostsRequestDto;
import com.example.demo2.dto.PostsResponseDto;
import com.example.demo2.exception.PostForbiddenException;
import com.example.demo2.exception.PostNotFoundException;
import com.example.demo2.exception.UserNotFoundException;
import com.example.demo2.repository.PostsRepository;
import com.example.demo2.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PostService {
    private final PostsRepository postsRepository;
    private final UserRepository userRepository;

    public PostService(PostsRepository postsRepository, UserRepository userRepository) {
        this.postsRepository = postsRepository;
        this.userRepository = userRepository;
    }
    public PostsResponseDto create(PostsRequestDto req, String clientToken) {
        User user = userRepository.findById(req.userId())                       // 작성자 찾기
                .orElseThrow(() -> new UserNotFoundException(req.userId()));    // 없으면 404
        Posts post = postsRepository.save(new Posts(req.title(), req.content(), clientToken, user));
        return PostsResponseDto.from(post, clientToken);
    }
    public List<PostsResponseDto> findAll(String clientToken) {
        System.out.println("요청 처리 객체: " + this.hashCode());
        return postsRepository.findAll().stream().map(post -> PostsResponseDto.from(post, clientToken)).toList();
    }

    // store에서 특정 데이터 찾기
    public PostsResponseDto findOne(Long id, String clientToken) {
        Posts post = postsRepository.findById(id).orElseThrow(() -> new PostNotFoundException(id));
        return PostsResponseDto.from(post, clientToken);
    }

    // 업데이트
    public PostsResponseDto update(Long id, PostsRequestDto req, String clientToken){
        Posts post = postsRepository.findById(id).orElseThrow(() -> new PostNotFoundException(id));
        if (!post.clientToken().equals(clientToken)) throw new PostForbiddenException();
        post.update(req.title(), req.content());
        return PostsResponseDto.from(postsRepository.save(post), clientToken);
    }

    //삭제
    public void delete(Long id, String clientToken){
        Posts post = postsRepository.findById(id).orElseThrow(() -> new PostNotFoundException(id));                                               // 꺼내기
        if (!post.clientToken().equals(clientToken)) throw new PostForbiddenException();  // 남의 글이면 403
        postsRepository.deleteById(id);
    }
}
