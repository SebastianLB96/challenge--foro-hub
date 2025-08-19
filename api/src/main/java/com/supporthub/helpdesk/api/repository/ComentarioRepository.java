package com.supporthub.helpdesk.api.repository;

import com.supporthub.helpdesk.api.modelo.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
}
