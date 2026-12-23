package com.example.demo2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PostsRequestDto(
        @NotBlank(message = "내용이 없습니다.") String content,
        @NotBlank(message = "제목이 없습니다.") @Size(max = 20) String title
) {
}
