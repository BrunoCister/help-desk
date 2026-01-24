package com.app.helpdesk.dto;

import com.app.helpdesk.entity.Prioridade;
import com.app.helpdesk.entity.Status;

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
