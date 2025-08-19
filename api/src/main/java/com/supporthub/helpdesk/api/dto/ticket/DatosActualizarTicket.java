package com.supporthub.helpdesk.api.dto.ticket;

import com.supporthub.helpdesk.api.modelo.Categoria;
import com.supporthub.helpdesk.api.modelo.Estado;
import com.supporthub.helpdesk.api.modelo.Usuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosActualizarTicket(
        @NotNull
        Long id,
        @NotBlank
        String titulo,
        @NotBlank
        String mensaje,
        @NotNull
        Estado estado,
        @NotNull
        Long autorId,
        @NotNull
        Long categoriaId) {
}
