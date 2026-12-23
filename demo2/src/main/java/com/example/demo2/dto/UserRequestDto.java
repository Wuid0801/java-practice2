package com.example.demo2.dto;
// 데이터 전달 객체

//public final class UserRequestDto {
//    private final String name;
//    private final int age;
//
//    public UserRequestDto(String name, int age) {
//        this.age = age;
//        this.name = name;
//    }
//
//    public String name() {
//        return name;
//    }
//
//    public int age() {
//        return age;
//    }
//}

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDto(
        @NotBlank(message = "이름은 필수") String name,
        @Min(value = 0, message = "나이는 0이상")int age
) {
}
