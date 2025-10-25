package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.access.AccessDeniedException; // Para 403 o 401

import java.util.HashMap;
import java.util.Map;

// Manejador centralizado de excepciones para toda la aplicación
@ControllerAdvice
public class GlobalExceptionHandler {

    // Maneja errores de validación de datos (cuando usamos @Valid) [cite: 12]
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST); // 400 Bad Request
    }

    // Maneja excepciones lanzadas por ResponseStatusException (ej. 404 en el TaskController) [cite: 18]
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<String> handleResponseStatusException(ResponseStatusException ex) {
        return new ResponseEntity<>(ex.getReason(), ex.getStatusCode());
    }

    // Maneja errores de acceso (ej. un usuario sin permisos suficientes)
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<String> handleAccessDeniedException(AccessDeniedException ex) {
        // Aunque el JWT ya maneja el 401, este es útil para 403 (Forbidden)
        return new ResponseEntity<>("Acceso denegado: No tienes permiso para este recurso.", HttpStatus.FORBIDDEN);
    }

    // Manejo genérico para errores no capturados [cite: 18]
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {
        return new ResponseEntity<>("Error interno del servidor.", HttpStatus.INTERNAL_SERVER_ERROR); // 500
    }
}