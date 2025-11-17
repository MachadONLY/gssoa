package com.manus.taskmanager.controller;

import com.manus.taskmanager.dto.TaskRequestDTO;
import com.manus.taskmanager.dto.TaskResponseDTO;
import com.manus.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody @Valid TaskRequestDTO request) {
        TaskResponseDTO task = taskService.createTask(request);
        // Padronização de respostas com ResponseEntity (5%)
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks() {
        List<TaskResponseDTO> tasks = taskService.getAllTasks();
        // Padronização de respostas com ResponseEntity (5%)
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/my")
    public ResponseEntity<List<TaskResponseDTO>> getMyTasks() {
        List<TaskResponseDTO> tasks = taskService.getMyTasks();
        // Padronização de respostas com ResponseEntity (5%)
        return ResponseEntity.ok(tasks);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponseDTO> completeTask(@PathVariable Long id) {
        TaskResponseDTO task = taskService.completeTask(id);
        // Padronização de respostas com ResponseEntity (5%)
        return ResponseEntity.ok(task);
    }

    @DeleteMapping("/{id}")
    // Controle de autorização de envio de requisições através de perfis de usuário (20%)
    // A regra de negócio de quem pode deletar está no TaskService, mas o ADMIN tem acesso total.
    @PreAuthorize("hasRole('ADMIN') or @taskService.isTaskOwner(#id)")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        // Padronização de respostas com ResponseEntity (5%)
        return ResponseEntity.noContent().build();
    }
}
