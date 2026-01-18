package com.blogapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Welcome to Blog Management REST API");
        response.put("version", "1.0.0");
        response.put("status", "running");
        response.put("api_documentation", "/swagger-ui/index.html");
        response.put("h2_console", "/h2-console");
        response.put("endpoints", Map.of(
            "posts", "/api/posts",
            "categories", "/api/categories",
            "comments", "/api/posts/{postId}/comments"
        ));
        return ResponseEntity.ok(response);
    }
}
