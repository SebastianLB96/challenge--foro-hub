package com.supporthub.helpdesk.api.dto.ticket;

import com.supporthub.helpdesk.api.modelo.Ticket;

public record DatosListadoTicket(Long id, String titulo, String mensaje, String autor, String categoria) {

    public DatosListadoTicket(Ticket ticket) {
        this(ticket.getId(), ticket.getTitulo(), ticket.getMensaje(), ticket.getAutor().getNombre(),
                ticket.getCategoria().getNombre());
    }
}
