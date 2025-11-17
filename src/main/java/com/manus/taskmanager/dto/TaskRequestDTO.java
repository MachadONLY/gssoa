package com.manus.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;

public record TaskRequestDTO(
        @NotBlank(message = "O título da tarefa é obrigatório")
        String title,
        String description
) {
}
