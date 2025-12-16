package com.example.springs.Controller;

import com.example.springs.Model.User;
import com.example.springs.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user){
        authService.register(user);
        return ResponseEntity.status(200).body("User registered successfully");
    }
}
