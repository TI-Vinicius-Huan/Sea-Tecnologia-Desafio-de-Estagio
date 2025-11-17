package com.seatecnologia.desafio.controller;

// IMPORTS NECESSÁRIOS
import com.seatecnologia.desafio.model.User;
import com.seatecnologia.desafio.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
// FIM IMPORTS

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.seatecnologia.desafio.dto.LoginRequest; // Mantido
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    // ✅ PASSO 1: INJETAR O AUTHSERVICE
    @Autowired
    private AuthService authService;

    @GetMapping("/test")
    public String test() {
        return "Auth test working!";
    }

    // 🔥 MÉTODO ANTIGO (COM PROBLEMA) SUBSTITUÍDO:
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        
        // ✅ PASSO 2: USAR O AUTHSERVICE PARA AUTENTICAR
        User user = authService.authenticate(request.getUsername(), request.getPassword());
        
        // Se o usuário for válido (não nulo)
        if (user != null) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Login successful");
            response.put("username", user.getUsername());
            response.put("token", "jwt-token-exemplo"); // (A geração de token real precisaria do Spring Security)
            return ResponseEntity.ok(response);
        } else {
            // Se authService.authenticate retornar nulo, as credenciais estão erradas
            return ResponseEntity.status(401).body("Credenciais inválidas");
        }
    }

    // (Este endpoint não foi alterado)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody LoginRequest request) {
        // (Isso é uma simulação de registro, não está salvando no banco)
        Map<String, String> response = new HashMap<>();
        response.put("message", "Usuário registrado com sucesso (simulado)");
        response.put("username", request.getUsername());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user")
    public String getUser() {
        return "User data";
    }
}