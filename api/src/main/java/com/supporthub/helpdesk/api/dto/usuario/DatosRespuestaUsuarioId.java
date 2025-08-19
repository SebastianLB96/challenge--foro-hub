package com.supporthub.helpdesk.api.dto.usuario;

import com.supporthub.helpdesk.api.modelo.Usuario;

public record DatosComentarioUsuarioId(String nombre, String email, String contrasena, String tipo) {

    public DatosComentarioUsuarioId(Usuario usuario) {
        this(usuario.getNombre(), usuario.getEmail(), usuario.getContrasena(), usuario.getTipo().toString());
    }
}
