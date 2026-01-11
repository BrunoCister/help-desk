package com.app.help_desk.repository;

import com.app.help_desk.entity.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

    List<Comentario> findByTicketId(Long ticketId);
}


// AINDA NAO SUBI PRO GIT! SUBIR PRO GIT E CONTINUAR