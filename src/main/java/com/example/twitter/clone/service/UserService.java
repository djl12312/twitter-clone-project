package com.example.twitter.clone.service;

import com.example.twitter.clone.dto.UserResponse;
import com.example.twitter.clone.entity.User;
import com.example.twitter.clone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserResponse getUserProfile(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다"));
        return UserResponse.from(user);
    }
}
