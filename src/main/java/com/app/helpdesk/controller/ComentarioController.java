package com.app.helpdesk.controller;

import com.app.helpdesk.dto.ComentarioRequestDTO;
import com.app.helpdesk.dto.ComentarioResponseDTO;
import com.app.helpdesk.service.ComentarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {

    private final ComentarioService comentarioService;

    public ComentarioController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }

    @PostMapping("/ticket/{ticketId}/user/{userId}")
    public ResponseEntity<ComentarioResponseDTO> adicionarComentario(
            @PathVariable Long ticketId,
            @PathVariable Long userId,
            @RequestBody ComentarioRequestDTO dto
    ) {
        ComentarioResponseDTO response =
                comentarioService.adicionarComentario(ticketId, userId, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<List<ComentarioResponseDTO>> listarPorTicket(
            @PathVariable Long ticketId
    ) {
        return ResponseEntity.ok(
                comentarioService.listarPorTicket(ticketId)
        );
    }
}
