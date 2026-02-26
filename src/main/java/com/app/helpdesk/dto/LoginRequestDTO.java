package com.app.helpdesk.dto;

public record LoginRequestDTO(
        String email,
        String senha
) {
}
