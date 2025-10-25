package com.example.demo.repository;

import com.example.demo.model.Task;
import com.example.demo.model.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable; // Para la paginación [cite: 9]
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Método para paginación, filtrado por estado y búsqueda por título [cite: 9, 14]
    Page<Task> findByUserIdAndStatusAndTitleContainingIgnoreCase(
            Long userId,
            TaskStatus status,
            String title,
            Pageable pageable);

    // Método para asegurar que el usuario solo acceda a su tarea
    Optional<Task> findByIdAndUserId(Long id, Long userId);
}