package com.example.demo2.service;
// 비즈니스 로직

import com.example.demo2.domain.User;
import com.example.demo2.dto.UserRequestDto;
import com.example.demo2.dto.UserResponseDto;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService{
    private final Map<Long, User> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong();

    public UserResponseDto create(UserRequestDto req){
        long id = seq.incrementAndGet();
        User user = new User(id, req.name(), req.age());
        store.put(id, user);
        return UserResponseDto.from(user);
    }
}