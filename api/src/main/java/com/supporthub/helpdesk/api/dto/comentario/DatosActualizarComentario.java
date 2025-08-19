package com.supporthub.helpdesk.api.dto.comentario;

import com.supporthub.helpdesk.api.modelo.Ticket;
import com.supporthub.helpdesk.api.modelo.Usuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DatosActualizarComentario(
        @NotNull
        Long id,
        @NotBlank
        String mensaje,
        @NotNull
        Long ticketId,
        @NotBlank
        Long autorId,
        @NotNull
        Boolean solucion) {
}
