package com.supporthub.helpdesk.api.dto.usuario;

import com.supporthub.helpdesk.api.modelo.Tipo;

public record DatosActualizarUsuario(Long id, String nombre, String email, String contrasena, Tipo tipo) {
}
