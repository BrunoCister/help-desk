package com.app.helpdesk.service;

import com.app.helpdesk.dto.ComentarioRequestDTO;
import com.app.helpdesk.dto.ComentarioResponseDTO;
import com.app.helpdesk.entity.Comentario;
import com.app.helpdesk.entity.Ticket;
import com.app.helpdesk.entity.User;
import com.app.helpdesk.repository.ComentarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final TicketService ticketService;
    private final UserService userService;

    public ComentarioService(
            ComentarioRepository comentarioRepository,
            TicketService ticketService,
            UserService userService
    ) {
        this.comentarioRepository = comentarioRepository;
        this.ticketService = ticketService;
        this.userService = userService;
    }

    public ComentarioResponseDTO adicionarComentario(
            Long ticketId,
            Long userId,
            ComentarioRequestDTO dto
    ) {

        Ticket ticket = ticketService.buscarPorId(ticketId);
        User user = userService.buscarPorId(userId);

        Comentario comentario = Comentario.builder()
                .mensagem(dto.mensagem())
                .ticket(ticket)
                .user(user)
                .build();

        Comentario comentarioSalvo = comentarioRepository.save(comentario);

        return new ComentarioResponseDTO(
                comentarioSalvo.getId(),
                comentarioSalvo.getMensagem(),
                comentarioSalvo.getUser().getNome(),
                comentarioSalvo.getCriadoEm()
        );
    }

    public List<ComentarioResponseDTO> listarPorTicket(Long ticketId) {

        return comentarioRepository.findByTicketId(ticketId).stream()
                .map(comentario -> new ComentarioResponseDTO(
                        comentario.getId(),
                        comentario.getMensagem(),
                        comentario.getUser().getNome(),
                        comentario.getCriadoEm()
                ))
                .toList();
    }
}