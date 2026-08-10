package com.example.recipe_manager.controllers;

import com.example.recipe_manager.dtos.LoginRequest;
import com.example.recipe_manager.dtos.SignRequest;
import com.example.recipe_manager.models.User;
import com.example.recipe_manager.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignRequest req) {
        User user = authService.signup(req);
        return ResponseEntity.ok(Map.of(
                "id", user.getId(),
                "username", user.getUsername(),
                "email", user.getEmail()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        User user = authService.login(req);
        return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "userId", user.getId()
        ));
    }
}
