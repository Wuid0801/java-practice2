package com.example.demo2.exception;

import org.springframework.beans.factory.parsing.Problem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)                 // 사용자 없음 → 404
    public ProblemDetail handleUserNotFound(UserNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class) // 공통 - 400
    public ProblemDetail handleValidation(MethodArgumentNotValidException e){
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(error->error.getDefaultMessage())
                .collect(Collectors.joining());
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, message);
    }
    @ExceptionHandler(PostNotFoundException.class) // 게시글 없음 - 404
    public ProblemDetail handlePostNotFound(PostNotFoundException e){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(PostForbiddenException.class) // 동일한 사용자가 아님 - 403
    public ProblemDetail UserNotFoundException(PostForbiddenException e){
        return ProblemDetail.forStatusAndDetail(HttpStatus.FORBIDDEN, e.getMessage());
    }
}
