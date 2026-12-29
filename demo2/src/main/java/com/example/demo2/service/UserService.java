package com.example.demo2.service;
// 비즈니스 로직

import com.example.demo2.domain.User;
import com.example.demo2.dto.UserRequestDto;
import com.example.demo2.dto.UserResponseDto;
import com.example.demo2.exception.UserNotFoundException;
import com.example.demo2.repository.UserRepository;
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
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDto create(UserRequestDto req) {
        User user = userRepository.save(new User(req.name(), req.age()));
        return UserResponseDto.from(user);
    }
    //find all 기존 store 유저 데이터에서 찾기
    public List<UserResponseDto> findAll() {
        return userRepository.findAll().stream().map(UserResponseDto::from).toList();
    }

    // store에서 특정 데이터 찾기
    public UserResponseDto findOne(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        return UserResponseDto.from(user);
    }

    // store에서 찾아서 수정해야겠지요 성공 메세지도 보내고
    public UserResponseDto update(Long id, UserRequestDto req) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));                     // findOne과 똑같이 찾기
        user.update(req.name(), req.age());             // 새 값으로 바꾸기
        return UserResponseDto.from(userRepository.save(user));
    }

    // 똑같이 store에서 제거후 반환 근데 뭘 반환?
    public void delete(Long id) {
        if (!userRepository.existsById(id)) throw new UserNotFoundException(id);
        userRepository.deleteById(id);                             // 지우기
    }
}