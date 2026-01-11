package com.app.help_desk.dto;

import java.time.LocalDateTime;

public record ComentarioResponseDTO(
        Long id,
        String mensagem,
        String userNome,
        LocalDateTime criadoEm
) {}
