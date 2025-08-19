package com.supporthub.helpdesk.api.dto.comentario;

import com.supporthub.helpdesk.api.modelo.Comentario;

public record DatosRetornoComentario(String mensaje, String ticket, String autor) {

    public DatosRetornoComentario(Comentario comentario) {
        this(comentario.getMensaje(), comentario.getTicket().getTitulo(), comentario.getAutor().getNombre());
    }
}
