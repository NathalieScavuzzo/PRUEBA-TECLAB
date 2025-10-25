package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.model.TaskStatus;
import com.example.demo.model.User;
import com.example.demo.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Inyección de dependencia de TaskRepository
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // 1. Obtiene tareas con paginación, filtrado y búsqueda
    public Page<Task> findTasks(Long userId, int page, int size, TaskStatus status, String title) {

        Pageable pageable = PageRequest.of(page, size);
        String searchTitle = (title == null) ? "" : title; // Si no hay título, buscamos todo

        // El repositorio filtra por el dueño (userId) y aplica los filtros de estado y título
        return taskRepository.findByUserIdAndStatusAndTitleContainingIgnoreCase(
                userId, status, searchTitle, pageable);
    }

    // 2. Obtener una tarea, verificando que pertenezca al usuario
    public Optional<Task> getTaskByIdAndUser(Long id, Long userId) {
        return taskRepository.findByIdAndUserId(id, userId);
    }

    // 3. Guardar (Crear/Actualizar) una tarea
    public Task saveTask(Task task, User user) {
        task.setUser(user); // Asigna la tarea al usuario que la está creando/modificando
        return taskRepository.save(task);
    }

    // 4. Eliminar una tarea
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}