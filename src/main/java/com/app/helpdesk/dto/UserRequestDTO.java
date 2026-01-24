package com.app.helpdesk.dto;

public record UserRequestDTO(
        String nome,
        String email,
        String senha
) {}
