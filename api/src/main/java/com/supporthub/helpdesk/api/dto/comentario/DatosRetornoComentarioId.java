package com.supporthub.helpdesk.api.dto.comentario;

import com.supporthub.helpdesk.api.dto.ticket.DatosComentarioTicket;
import com.supporthub.helpdesk.api.dto.usuario.DatosComentarioUsuario;
import com.supporthub.helpdesk.api.modelo.Comentario;

public record DatosRetornoComentarioId(String mensaje, DatosComentarioTicket ticket, String fechaCreacion, DatosComentarioUsuario autor, String solucion) {

    public DatosRetornoComentarioId(Comentario comentario) {
        this(comentario.getMensaje(), new DatosComentarioTicket(comentario.getTicket()), comentario.getFechaCreacion().toString(),
                new DatosComentarioUsuario(comentario.getAutor()), comentario.getSolucion().toString());
    }
}
