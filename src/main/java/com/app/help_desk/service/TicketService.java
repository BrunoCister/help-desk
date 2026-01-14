package com.app.help_desk.service;

import com.app.help_desk.dto.TicketRequestDTO;
import com.app.help_desk.dto.TicketResponseDTO;
import com.app.help_desk.entity.Ticket;
import com.app.help_desk.entity.User;
import com.app.help_desk.exception.ResourceNotFoundException;
import com.app.help_desk.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserService userService;

    public TicketService(TicketRepository ticketRepository, UserService userService) {
        this.ticketRepository = ticketRepository;
        this.userService = userService;
    }

    public TicketResponseDTO criarTicket(Long userId, TicketRequestDTO dto) {

        User user = userService.buscarPorId(userId);

        Ticket ticket = Ticket.builder()
                .titulo(dto.titulo())
                .descricao(dto.descricao())
                .prioridade(dto.prioridade())
                .user(user)
                .build();

        Ticket ticketSalvo = ticketRepository.save(ticket);

        return new TicketResponseDTO(
                ticketSalvo.getId(),
                ticketSalvo.getTitulo(),
                ticketSalvo.getDescricao(),
                ticketSalvo.getStatus(),
                ticketSalvo.getPrioridade(),
                ticketSalvo.getCriadoEm(),
                ticketSalvo.getUser().getNome()
        );
    }

    public List<TicketResponseDTO> listarTicketsPorUsuario(Long userId) {

        return ticketRepository.findByUserId(userId).stream()
                .map(ticket -> new TicketResponseDTO(
                        ticket.getId(),
                        ticket.getTitulo(),
                        ticket.getDescricao(),
                        ticket.getStatus(),
                        ticket.getPrioridade(),
                        ticket.getCriadoEm(),
                        ticket.getUser().getNome()
                ))
                .toList();
    }

    public Ticket buscarPorId(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket não encontrado"));
    }
}
