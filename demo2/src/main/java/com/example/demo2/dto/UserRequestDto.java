package com.example.demo2.dto;
// 데이터 전달 객체

public final class UserRequestDto {
    private final String name;
    private final int age;

    public UserRequestDto(String name, int age) {
        this.age = age;
        this.name = name;
    }

    public String name() {
        return name;
    }

    public int age() {
        return age;
    }
}
