package com.supporthub.helpdesk.api.dto.comentario;

import com.supporthub.helpdesk.api.modelo.Comentario;

public record DatosListadoComentario(Long id, String mensaje, String ticket, String autor) {

    public DatosListadoComentario(Comentario comentario) {
        this(comentario.getId(), comentario.getMensaje(), comentario.getTicket().getTitulo(), comentario.getAutor().getNombre());
    }
}
