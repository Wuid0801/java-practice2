package com.example.demo2;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/users")
public class UserController {
    public record User(Long id, String name, int age) {}
    public UserController() {
        System.out.println("com.example.demo2.UserController 생성됨");
    }
    // DB 대신 메모리에 저장 (서버 재시작하면 사라짐)
    private final Map<Long, User> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong();

    @GetMapping
    public Collection<User> findAll() {
        System.out.println("요청 처리 객체: " + this.hashCode());
        return store.values();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findOne(@PathVariable Long id) {
        User user = store.get(id);
        return user == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    }

    @PostMapping
    public User create(@RequestBody User req) {
        long id = seq.incrementAndGet();
        User user = new User(id, req.name(), req.age());
        store.put(id, user);
        return user;
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User req) {
        if (!store.containsKey(id)) return ResponseEntity.notFound().build();
        User user = new User(id, req.name(), req.age());
        store.put(id, user);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return store.remove(id) == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.noContent().build();
    }
}