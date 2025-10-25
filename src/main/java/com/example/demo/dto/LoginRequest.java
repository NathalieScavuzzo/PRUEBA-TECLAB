package com.example.demo.dto;

import lombok.Data;
import lombok.NoArgsConstructor; // Asegura que el constructor sin argumentos exista
import lombok.AllArgsConstructor; // Opcional, pero útil

// src/main/java/com/example/demo/dto/LoginRequest.java

@Data // Genera getters y setters
@NoArgsConstructor // Genera el constructor vacío
@AllArgsConstructor // Genera el constructor con todos los argumentos
public class LoginRequest {
    private String username;
    private String password;
}