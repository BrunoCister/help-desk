package com.app.help_desk.dto;

import com.app.help_desk.entity.Prioridade;
import com.app.help_desk.entity.Status;

import java.time.LocalDateTime;

public record TicketResponseDTO(
        Long id,
        String titulo,
        String descricao,
        Status status,
        Prioridade prioridade,
        LocalDateTime criadoEm,
        String userNome
) {}
