package com.example.demo2.controller;
// api 요청 응답

import com.example.demo2.dto.UserRequestDto;
import com.example.demo2.dto.UserResponseDto;
import com.example.demo2.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        System.out.println("com.example.demo2.controller.UserController 생성됨");
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDto> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UserResponseDto findOne(@PathVariable Long id) {
        return userService.findOne(id);
    }
//    식당으로 비유하면
//    @RestController: 홀 직원으로 채용
//    @PostMapping: 그 직원에게 "주문은 네가 받아"라고 맡긴 업무
//    @Service: 주방 요리사로 채용

    @PostMapping
    public ResponseEntity<UserResponseDto> create(@Valid @RequestBody UserRequestDto req) {
        UserResponseDto user = userService.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @PutMapping("/{id}")
    public UserResponseDto update(@PathVariable Long id,@Valid @RequestBody UserRequestDto req) {
        return userService.update(id, req);
    } // null이면 404, 성공이면 200

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);                       // 1. 지우기 (없으면 여기서 예외 → 404)
        return ResponseEntity.noContent().build();
    }
}