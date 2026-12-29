package com.example.demo2.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "posts")
public class Posts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    @Column(columnDefinition = "TEXT")    // 표에서 TEXT로 만들었음
    private String content;
    private String clientToken;           // 표의 client_token과 자동으로 연결됨

    @ManyToOne                            // 글 여러 개(Many)가 회원 한 명(One)에게
    @JoinColumn(name = "user_id")         // 외래 키 칸 이름
    private User user;

    protected Posts() {}

    public Posts(String title, String content, String clientToken, User user) {
        this.title = title;
        this.content = content;
        this.clientToken = clientToken;
        this.user = user;
    }

    public Long id() { return id; }
    public String title() { return title; }
    public String content() { return content; }
    public String clientToken() { return clientToken; }
    public User user() { return user; }

    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}