package com.ricardo.jacinto.bautista.proyecto_integrador.controller;


import com.ricardo.jacinto.bautista.proyecto_integrador.model.User;
import com.ricardo.jacinto.bautista.proyecto_integrador.dto.LoginRequest;
import com.ricardo.jacinto.bautista.proyecto_integrador.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Permite peticiones desde Android
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest loginRequest) {
        Optional<User> user = userRepository.findByEmailAndPassword(
                loginRequest.getEmail(), loginRequest.getPassword());

        Map<String, String> response = new HashMap<>();
        if (user.isPresent()) {
            response.put("message", "Login correcto");
            return ResponseEntity.ok(response);
        } else {
            response.put("message", "Credenciales incorrectas");
            return ResponseEntity.status(401).body(response);
        }
    }
}
