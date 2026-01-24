package com.app.helpdesk.dto;

import com.app.helpdesk.entity.Role;

import java.time.LocalDateTime;

public record UserResponseDTO(
        Long id,
        String nome,
        String email,
        Role role,
        LocalDateTime criadoEm
) {}
