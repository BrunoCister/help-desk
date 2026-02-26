package com.app.helpdesk.dto;

import com.app.helpdesk.entity.Role;

public record UserRequestDTO(
        String nome,
        String email,
        String senha,
        Role role
) {}
