package com.example.demo2.service;
// 비즈니스 로직

import com.example.demo2.domain.User;
import com.example.demo2.dto.UserRequestDto;
import com.example.demo2.dto.UserResponseDto;
import com.example.demo2.exception.UserNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.net.UnknownServiceException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final Map<Long, User> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong();

    public UserResponseDto create(UserRequestDto req) {
        long id = seq.incrementAndGet();
        User user = new User(id, req.name(), req.age());
        store.put(id, user);
        return UserResponseDto.from(user);
    }

    //find all 기존 store 유저 데이터에서 찾기
    public List<UserResponseDto> findAll() {
        System.out.println("요청 처리 객체: " + this.hashCode());
        return store.values().stream().map(UserResponseDto::from).toList();
    }

    // store에서 특정 데이터 찾기
    public UserResponseDto findOne(Long id) {
        User user = store.get(id);
        if(user == null) throw new UserNotFoundException(id);
        return UserResponseDto.from(user);
    }

    // store에서 찾아서 수정해야겠지요 성공 메세지도 보내고
    public UserResponseDto update(Long id, UserRequestDto req){
        if (!store.containsKey(id)) throw new UserNotFoundException(id);
        User user = new User(id, req.name(), req.age());
        store.put(id, user);
        return UserResponseDto.from(user);
    }

    // 똑같이 store에서 제거후 반환 근데 뭘 반환?
    public void delete(Long id){
        if(!store.containsKey(id)) throw new UserNotFoundException(id);
        store.remove(id);
    }
}