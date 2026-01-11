package com.app.help_desk.dto;

public record UserRequestDTO(
        String nome,
        String email,
        String senha
) {}
