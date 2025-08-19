package com.supporthub.helpdesk.api.dto.ticket;

import com.supporthub.helpdesk.api.dto.categoria.DatosComentarioCategoria;
import com.supporthub.helpdesk.api.dto.usuario.DatosComentarioUsuario;
import com.supporthub.helpdesk.api.modelo.Ticket;

public record DatosComentarioTicketId(Long id, String titulo, String mensaje, String fechaCreacion, String estado, DatosComentarioUsuario autor,
                                     DatosComentarioCategoria categoria) {

    public DatosComentarioTicketId(Ticket ticket) {
        this(ticket.getId(), ticket.getTitulo(), ticket.getMensaje(), ticket.getFechaCreacion().toString(),
                ticket.getEstado().toString(), new DatosComentarioUsuario(ticket.getAutor()),
                new DatosComentarioCategoria(ticket.getCategoria()));
    }
}
