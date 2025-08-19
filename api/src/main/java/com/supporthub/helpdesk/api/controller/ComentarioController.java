package com.supporthub.helpdesk.api.controller;

import com.supporthub.helpdesk.api.dto.comentario.*;
import com.supporthub.helpdesk.api.modelo.Estado;
import com.supporthub.helpdesk.api.modelo.Comentario;
import com.supporthub.helpdesk.api.modelo.Ticket;
import com.supporthub.helpdesk.api.modelo.Usuario;
import com.supporthub.helpdesk.api.repository.ComentarioRepository;
import com.supporthub.helpdesk.api.repository.TicketRepository;
import com.supporthub.helpdesk.api.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {

    private final ComentarioRepository comentarioRepository;
    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;

    public ComentarioController(ComentarioRepository comentarioRepository, TicketRepository ticketRepository, UsuarioRepository usuarioRepository) {
        this.comentarioRepository = comentarioRepository;
        this.ticketRepository = ticketRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping
    public ResponseEntity<DatosRetornoComentario> registrar(@RequestBody DatosRegistroComentario datosRegistro, UriComponentsBuilder uri) {
        Ticket ticket = ticketRepository.getReferenceById(datosRegistro.ticketId());
        if (ticket.getEstado() == Estado.CERRADO) {
           return ResponseEntity.unprocessableEntity().build();
        }

        Usuario autor = usuarioRepository.getReferenceById(datosRegistro.autorId());
        Comentario comentario = comentarioRepository.save(new Comentario(datosRegistro, ticket, autor));
        ticket.agregarComentario(comentario);
        DatosRetornoComentario datosComentario = new DatosRetornoComentario(comentario);
        URI url = uri.path("/comentarios/{id}").buildAndExpand(comentario.getId()).toUri();
        return ResponseEntity.created(url).body(datosComentario);
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoComentario>> listar(@PageableDefault(size = 10) Pageable paginacion) {
        return ResponseEntity.ok(comentarioRepository.findAll(paginacion).map(DatosListadoComentario::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosRetornoComentarioId> retornaDatos(@PathVariable Long id) {
        Comentario comentario = comentarioRepository.getReferenceById(id);
        return ResponseEntity.ok(new DatosRetornoComentarioId(comentario));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DatosRetornoComentario> actualizar(@RequestBody DatosActualizarComentario datosActualizar) {
        Comentario comentario = comentarioRepository.getReferenceById(datosActualizar.id());
        Ticket ticket = ticketRepository.getReferenceById(datosActualizar.ticketId());
        Usuario autor = usuarioRepository.getReferenceById(datosActualizar.autorId());
        comentario.actualizarDatos(datosActualizar, ticket, autor);
        return ResponseEntity.ok( new DatosRetornoComentario(comentario));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Comentario comentario = comentarioRepository.getReferenceById(id);
        comentarioRepository.delete(comentario);
        return ResponseEntity.noContent().build();
    }
}
