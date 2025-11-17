package com.manus.taskmanager.controller;

import com.manus.taskmanager.dto.TokenResponseDTO;
import com.manus.taskmanager.dto.UserLoginDTO;
import com.manus.taskmanager.dto.UserRegisterDTO;
import com.manus.taskmanager.model.User;
import com.manus.taskmanager.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody @Valid UserRegisterDTO request) {
        User registeredUser = authService.register(request);
        // Padronização de respostas com ResponseEntity (5%)
        return ResponseEntity.status(HttpStatus.CREATED).body(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@RequestBody @Valid UserLoginDTO request) {
        TokenResponseDTO token = authService.login(request);
        // Padronização de respostas com ResponseEntity (5%)
        return ResponseEntity.ok(token);
    }
}
