package com.app.helpdesk.dto;

import com.app.helpdesk.entity.Prioridade;

public record TicketRequestDTO(
        String titulo,
        String descricao,
        Prioridade prioridade
) {}
