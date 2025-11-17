package com.manus.taskmanager.dto;

import com.manus.taskmanager.model.Task;
import java.time.LocalDateTime;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        boolean completed,
        LocalDateTime createdAt,
        String createdBy
) {
    public TaskResponseDTO(Task task) {
        this(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.isCompleted(),
            task.getCreatedAt(),
            task.getUser().getUsername()
        );
    }
}
