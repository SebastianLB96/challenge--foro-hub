package com.supporthub.helpdesk.api.modelo;

import com.supporthub.helpdesk.api.dto.comentario.DatosActualizarComentario;
import com.supporthub.helpdesk.api.dto.comentario.DatosRegistroComentario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Table(name = "comentarios")
@Entity(name = "Comentario")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String mensaje;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;
    private Boolean solucion = false;

    public Comentario(DatosRegistroComentario datos, Ticket ticket, Usuario autor) {
        this.mensaje = datos.mensaje();
        this.ticket = ticket;
        this.autor = autor;
        this.solucion = datos.solucion();
        if (datos.solucion()) {
            this.ticket.setEstado(Estado.SOLUCIONADO);
        } else {
            this.ticket.setEstado(Estado.NO_SOLUCIONADO);
        }
    }

    public void actualizarDatos(DatosActualizarComentario datosActualizar, Ticket ticket, Usuario autor) {
        if (datosActualizar.mensaje() != null) {
            this.mensaje = datosActualizar.mensaje();
        }
        if (ticket != null) {
            this.ticket = ticket;
        }
        if (autor != null) {
            this.autor = autor;
        }
        if (datosActualizar.solucion() != this.solucion) {
            this.solucion = datosActualizar.solucion();
        }
    }
}
