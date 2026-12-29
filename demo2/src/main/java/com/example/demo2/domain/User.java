package com.example.demo2.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity                    // 이 클래스는 DB 표와 연결됨
@Table(name = "users")     // 연결할 표 이름
public class User {

    @Id                                                    // 기본 키
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // 번호는 MySQL이 발급
    private Long id;
    private String name;
    private int age;

    // JPA가 빈 객체를 만들 때 씀. 우리는 안 씀
    protected User() {
    }

    // 새 회원을 만들 때 씀. id는 DB가 정하니 받지 않음
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Long id() {
        return id;
    }

    public String name() {
        return name;
    }

    public int age() {
        return age;
    }

    // 회원 정보를 수정할 때 씀
    public void update(String name, int age) {
        this.name = name;
        this.age = age;
    }
}