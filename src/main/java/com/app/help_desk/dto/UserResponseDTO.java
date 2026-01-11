package com.app.help_desk.dto;

import com.app.help_desk.entity.Role;

import java.time.LocalDateTime;

public record UserResponseDTO(
        Long id,
        String nome,
        String email,
        Role role,
        LocalDateTime criadoEm
) {}
