package com.app.helpdesk.controller;

import com.app.helpdesk.dto.TicketRequestDTO;
import com.app.helpdesk.dto.TicketResponseDTO;
import com.app.helpdesk.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<TicketResponseDTO> criarTicket(
            @PathVariable Long userId,
            @RequestBody TicketRequestDTO dto
    ) {
        TicketResponseDTO response = ticketService.criarTicket(userId, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TicketResponseDTO>> listarPorUsuario(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(
                ticketService.listarTicketsPorUsuario(userId)
        );
    }
}
