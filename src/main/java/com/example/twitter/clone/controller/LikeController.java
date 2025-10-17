package com.example.twitter.clone.controller;

import com.example.twitter.clone.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeController {
    private final LikeService likeService;

    @PostMapping("/{postId}")
    public ResponseEntity<Map<String, Boolean>> toggleLike(@PathVariable Long postId, @RequestParam String username) {
        boolean isLiked = likeService.toggleLike(postId, username);
        return ResponseEntity.ok(Map.of("isLiked", isLiked));
    }

    @GetMapping("/{postId}/check")
    public ResponseEntity<Map<String, Boolean>> checkLike(@PathVariable Long postId, @RequestParam String username) {
        boolean isLiked = likeService.isLiked(postId, username);
        return ResponseEntity.ok(Map.of("isLiked", isLiked));
    }
}
