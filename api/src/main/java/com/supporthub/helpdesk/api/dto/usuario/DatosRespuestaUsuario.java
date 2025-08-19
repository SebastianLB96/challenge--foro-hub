package com.supporthub.helpdesk.api.dto.usuario;

import com.supporthub.helpdesk.api.modelo.Usuario;

public record DatosComentarioUsuario(String nombre, String email, String tipo) {

    public DatosComentarioUsuario(Usuario usuario) {
        this(usuario.getNombre(), usuario.getEmail(), usuario.getTipo().toString());
    }
}
