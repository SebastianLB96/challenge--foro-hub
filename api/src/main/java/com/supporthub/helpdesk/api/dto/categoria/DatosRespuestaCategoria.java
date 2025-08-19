package com.supporthub.helpdesk.api.dto.categoria;

import com.supporthub.helpdesk.api.modelo.Categoria;

public record DatosComentarioCategoria(String nombre, String categoria) {

    public DatosComentarioCategoria(Categoria categoria) {
        this(categoria.getNombre(), categoria.getCategoria());
    }
}
