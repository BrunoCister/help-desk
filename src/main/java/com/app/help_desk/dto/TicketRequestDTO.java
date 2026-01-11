package com.app.help_desk.dto;

import com.app.help_desk.entity.Prioridade;

public record TicketRequestDTO(
        String titulo,
        String descricao,
        Prioridade prioridade
) {}
