package com.manus.taskmanager.dto;

import com.manus.taskmanager.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRegisterDTO(
        @NotBlank(message = "O nome de usuário é obrigatório")
        String username,

        @NotBlank(message = "A senha é obrigatória")
        String password,

        @NotNull(message = "O perfil (Role) é obrigatório")
        Role role
) {
}
