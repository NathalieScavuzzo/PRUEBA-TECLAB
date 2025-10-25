package com.example.demo.controller;

import com.example.demo.model.Task;
import com.example.demo.model.TaskStatus;
import com.example.demo.model.User;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping("/tasks") // Mapeo: /tasks
@CrossOrigin(origins = "http://localhost:5173") // CORS
public class TaskController {

    private final TaskService taskService;

    // Inyección de TaskService
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Método auxiliar para obtener el usuario autenticado del JWT
    private User getAuthenticatedUser(Authentication authentication) {
        return (User) authentication.getPrincipal();
    }

    // GET /tasks?page=0&size=10&status=PENDIENTE&title=Busqueda
    // Listar tareas con paginación, filtrado y búsqueda [cite: 9, 14, 15]
    @GetMapping
    public Page<Task> getTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) String title,
            Authentication authentication // Recibe automáticamente la info del usuario desde el JWT
    ) {
        User user = getAuthenticatedUser(authentication);
        return taskService.findTasks(user.getId(), page, size, status, title);
    }

    // POST /tasks - Crear tarea [cite: 36]
    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody Task task, Authentication authentication) {
        User user = getAuthenticatedUser(authentication);
        Task createdTask = taskService.saveTask(task, user);
        return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
    }

    // PUT /tasks/{id} - Editar tarea [cite: 37]
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @Valid @RequestBody Task taskDetails, Authentication authentication) {
        User user = getAuthenticatedUser(authentication);

        // 1. Verificar si la tarea existe Y si pertenece al usuario actual
        Optional<Task> existingTaskOpt = taskService.getTaskByIdAndUser(id, user.getId());

        if (existingTaskOpt.isEmpty()) {
            // Error 404 si la tarea no existe o no le pertenece [cite: 18]
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarea no encontrada o no pertenece al usuario.");
        }

        Task existingTask = existingTaskOpt.get();

        // 2. Actualizar campos
        existingTask.setTitle(taskDetails.getTitle());
        existingTask.setDescription(taskDetails.getDescription());
        existingTask.setStatus(taskDetails.getStatus());
        existingTask.setDueDate(taskDetails.getDueDate());

        // 3. Guardar y devolver
        Task updatedTask = taskService.saveTask(existingTask, user);
        return ResponseEntity.ok(updatedTask);
    }

    // DELETE /tasks/{id} - Eliminar tarea [cite: 38]
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id, Authentication authentication) {
        User user = getAuthenticatedUser(authentication);

        // Verificar si la tarea existe y si pertenece al usuario actual
        if (taskService.getTaskByIdAndUser(id, user.getId()).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarea no encontrada o no pertenece al usuario.");
        }

        taskService.deleteTask(id);
        return ResponseEntity.noContent().build(); // 204 No Content [cite: 18]
    }
}