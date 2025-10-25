package com.example.demo.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

// Objeto que enviamos al frontend con el token JWT
@Data
@RequiredArgsConstructor
public class JwtResponse {
    private final String token;
    private final String type = "Bearer"; // Tipo de token
    // Nota: Usamos Lombok @RequiredArgsConstructor y 'final' para un constructor simple
}