package com.manus.taskmanager.service;

import com.manus.taskmanager.dto.TaskRequestDTO;
import com.manus.taskmanager.dto.TaskResponseDTO;
import com.manus.taskmanager.model.Role;
import com.manus.taskmanager.model.Task;
import com.manus.taskmanager.model.User;
import com.manus.taskmanager.repository.TaskRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    private User getCurrentUser() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO request) {
        User currentUser = getCurrentUser();
        Task task = new Task(request.title(), request.description(), currentUser);
        Task savedTask = taskRepository.save(task);
        return new TaskResponseDTO(savedTask);
    }

    public List<TaskResponseDTO> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(TaskResponseDTO::new)
                .collect(Collectors.toList());
    }

    public List<TaskResponseDTO> getMyTasks() {
        User currentUser = getCurrentUser();
        return taskRepository.findByUser(currentUser).stream()
                .map(TaskResponseDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public TaskResponseDTO completeTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new NoSuchElementException("Tarefa não encontrada com ID: " + taskId));

        // Regra de Negócio: Apenas o criador pode completar a tarefa
        User currentUser = getCurrentUser();
        if (!task.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("Você não tem permissão para completar esta tarefa.");
        }

        task.setCompleted(true);
        Task updatedTask = taskRepository.save(task);
        return new TaskResponseDTO(updatedTask);
    }

    @Transactional
    public void deleteTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new NoSuchElementException("Tarefa não encontrada com ID: " + taskId));

        // Regra de Negócio e Autorização: Apenas o criador ou um ADMIN pode deletar
        User currentUser = getCurrentUser();
        boolean isOwner = task.getUser().getId().equals(currentUser.getId());
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;

        if (!isOwner && !isAdmin) {
            throw new AccessDeniedException("Você não tem permissão para deletar esta tarefa.");
        }

        taskRepository.delete(task);
    }
}
