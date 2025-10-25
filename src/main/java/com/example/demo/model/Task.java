package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Data // Genera getters, setters, etc.
@NoArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // Requerido [cite: 11]
    private String description; // Requerido [cite: 11]

    @Enumerated(EnumType.STRING)
    private TaskStatus status; // Requerido (PENDIENTE, EN_PROGRESO, COMPLETADA) [cite: 11]

    private LocalDate dueDate; // Fecha de vencimiento [cite: 11]

    // Relación con el dueño de la tarea (muchas tareas a un usuario)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id") // Clave foránea que apunta al id del usuario
    private User user;
}