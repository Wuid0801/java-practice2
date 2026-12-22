package com.example.demo2.controller;
// api 요청 응답

import com.example.demo2.domain.User;
import com.example.demo2.dto.UserRequestDto;
import com.example.demo2.dto.UserResponseDto;
import com.example.demo2.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        System.out.println("com.example.demo2.controller.UserController 생성됨");
        this.userService = userService;
    }
    // DB 대신 메모리에 저장 (서버 재시작하면 사라짐)
    private final Map<Long, User> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong();

    @GetMapping
    public List<UserResponseDto> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> findOne(@PathVariable Long id) {
        UserResponseDto user = userService.findOne(id);
        return user == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    }
//    식당으로 비유하면
//    @RestController: 홀 직원으로 채용
//    @PostMapping: 그 직원에게 "주문은 네가 받아"라고 맡긴 업무
//    @Service: 주방 요리사로 채용

    @PostMapping
    public UserResponseDto create(@RequestBody UserRequestDto req) {
        return userService.create(req);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> update(@PathVariable Long id, @RequestBody UserRequestDto req) {
        UserResponseDto user = userService.update(id, req);
        return user == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    } // null이면 404, 성공이면 200

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = userService.delete(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}