package com.example.twitter.clone.controller;

import com.example.twitter.clone.dto.UserResponse;
import com.example.twitter.clone.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getUserProfile(@RequestParam String username) {
        UserResponse user = userService.getUserProfile(username);
        return ResponseEntity.ok(user);
    }
}
