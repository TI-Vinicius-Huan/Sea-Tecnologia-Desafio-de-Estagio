package com.seatecnologia.desafio.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.seatecnologia.desafio.model.LoginRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/test")
    public String test() {
        return "Auth test working!";
    }

    // 🔥 COLE ESTE NOVO MÉTODO AQUI:
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // Simulando autenticação
        if ("admin".equals(request.getUsername()) && "123456".equals(request.getPassword())) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Login successful");
            response.put("username", request.getUsername());
            response.put("token", "jwt-token-exemplo");
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body("Credenciais inválidas");
        }
    }

    // 🔥 E ESTE TAMBÉM:
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody LoginRequest request) {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Usuário registrado com sucesso");
        response.put("username", request.getUsername());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user")
    public String getUser() {
        return "User data";
    }
}