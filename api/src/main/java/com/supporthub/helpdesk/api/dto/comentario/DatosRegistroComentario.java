package com.supporthub.helpdesk.api.dto.comentario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosRegistroComentario(
        @NotBlank
        String mensaje,
        @NotNull
        Long ticketId,
        @NotNull
        Long autorId,
        @NotBlank
        Boolean solucion) {
}
