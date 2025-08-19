package com.supporthub.helpdesk.api.modelo;

import com.supporthub.helpdesk.api.dto.ticket.DatosActualizarTicket;
import com.supporthub.helpdesk.api.dto.ticket.DatosRegistroTicket;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Table(name= "tickets")
@Entity(name="Ticket")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensaje;
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.NO_RESPONDIDO;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "ticket_id", referencedColumnName = "id")
    private List<Comentario> comentarios = new ArrayList<>();

    public Ticket(DatosRegistroTicket datos, Usuario autor, Categoria categoria) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.autor = autor;
        this.categoria = categoria;
    }

    public void actualizarDatos(DatosActualizarTicket datosActualizar, Usuario autor, Categoria categoria) {
        if (datosActualizar.titulo() != null) {
            this.titulo = datosActualizar.titulo();
        }
        if (datosActualizar.mensaje() != null) {
            this.mensaje = datosActualizar.mensaje();
        }
        if (datosActualizar.estado() != datosActualizar.estado()) {
            this.estado = datosActualizar.estado();
        }
        if (autor != null) {
            this.autor = autor;
        }
        if (categoria != null) {
            this.categoria = categoria;
        }
    }

    public void agregarComentario(Comentario comentario) {
        this.comentarios.add(comentario);
        if (comentario.getSolucion()) {
            this.estado = Estado.SOLUCIONADO;
        } else {
            this.estado = Estado.NO_SOLUCIONADO;
        }
    }

    public void cerrarTicket() {
        this.estado = Estado.CERRADO;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}