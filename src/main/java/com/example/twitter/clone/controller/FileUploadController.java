package com.example.twitter.clone.controller;


import com.nimbusds.jose.util.Resource;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

@RestController
@RequestMapping("/api/upload")
@RequiredArgsConstructor
public class FileUploadController {

    private String uploadDir = "uploads/";

    /**
     * 프로필 이미지 업로드
     */
    @PostMapping("/profile")
    public ResponseEntity<Map<String, String>> uploadProfileImage(
            @RequestParam("image") MultipartFile file
    ) throws IOException {
        // 간단한 파일 저장 로직
        String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir).resolve(filename);
        Files.createDirectories(Paths.get(uploadDir));
        Files.copy(file.getInputStream(), filePath);
        String fileUrl = "/api/upload/profiles/" + filename;
        return ResponseEntity.ok(Map.of("imageUrl", fileUrl));
    }

    /**
     * 업로드된 이미지 서빙
     */
    @GetMapping("/profiles/{filename:.+}")
    public ResponseEntity<UrlResource> serveFile(@PathVariable String filename) throws IOException {
        Path filePath = Paths.get(uploadDir).resolve(filename).normalize();
        UrlResource resource = new UrlResource(filePath.toUri());

        if (!resource.exists()) {
            throw new RuntimeException("파일을 찾을 수 없습니다");
        }

        // Content-Type 자동 감지
        String contentType = Files.probeContentType(filePath);
        if (contentType == null) {
            contentType = "application/octet-stream";
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }
}
