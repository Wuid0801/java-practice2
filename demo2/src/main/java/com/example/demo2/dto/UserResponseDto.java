package com.example.demo2.dto;
// 데이터 전달 객체

import com.example.demo2.domain.User;

// UserResponseDto.java: 클라이언트에게 돌려주는 값
public record UserResponseDto(Long id, String name, int age) {
    public static UserResponseDto from(User user) {
        return new UserResponseDto(user.id(), user.name(), user.age());
    }
}