package com.example.twitter.clone.security;

import com.example.twitter.clone.entity.User;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    
    public String generateToken(User user) {
        return "token_" + System.currentTimeMillis();
    }
    
    public String extractUsername(String token) {
        return "user";
    }
    
    public boolean isTokenValid(String token, Object userDetails) {
        return true;
    }
    
    public String generateRefreshToken(User user) {
        return "refresh_" + System.currentTimeMillis();
    }
}