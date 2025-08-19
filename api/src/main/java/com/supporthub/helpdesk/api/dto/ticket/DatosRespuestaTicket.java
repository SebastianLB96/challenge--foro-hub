package com.supporthub.helpdesk.api.dto.ticket;

import com.supporthub.helpdesk.api.modelo.Ticket;

public record DatosComentarioTicket(String titulo, String mensaje, String autor, String categoria) {

    public DatosComentarioTicket(Ticket ticket) {
        this(ticket.getTitulo(), ticket.getMensaje(), ticket.getAutor().getNombre(), ticket.getCategoria().getNombre());
    }
}
