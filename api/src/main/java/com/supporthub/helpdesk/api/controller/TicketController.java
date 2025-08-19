package com.supporthub.helpdesk.api.controller;

import com.supporthub.helpdesk.api.dto.ticket.*;
import com.supporthub.helpdesk.api.modelo.Categoria;
import com.supporthub.helpdesk.api.modelo.Comentario;
import com.supporthub.helpdesk.api.modelo.Ticket;
import com.supporthub.helpdesk.api.modelo.Usuario;
import com.supporthub.helpdesk.api.repository.CategoriaRepository;
import com.supporthub.helpdesk.api.repository.ComentarioRepository;
import com.supporthub.helpdesk.api.repository.TicketRepository;
import com.supporthub.helpdesk.api.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;
    private final CategoriaRepository categoriaRepository;

    public TicketController(TicketRepository ticketRepository, UsuarioRepository usuarioRepository, CategoriaRepository categoriaRepository) {
        this.ticketRepository = ticketRepository;
        this.usuarioRepository = usuarioRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @PostMapping
    public ResponseEntity<DatosComentarioTicket> registrar(@RequestBody @Valid DatosRegistroTicket datosRegistro, UriComponentsBuilder uri) {
        Usuario autor = usuarioRepository.getReferenceById(datosRegistro.autorId());
        Categoria categoria = categoriaRepository.getReferenceById(datosRegistro.categoriaId());
        Ticket ticket = ticketRepository.save(new Ticket(datosRegistro, autor, categoria));
        DatosComentarioTicket datosComentario = new DatosComentarioTicket(ticket);
        URI url = uri.path("/tickets/{id}").buildAndExpand(ticket.getId()).toUri();
        return ResponseEntity.created(url).body(datosComentario);
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoTicket>> listar(@PageableDefault(size = 10)Pageable paginacion) {
        return ResponseEntity.ok(ticketRepository.findAll(paginacion).map(DatosListadoTicket::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosComentarioTicketId> retornaDatos(@PathVariable Long id) {
        Ticket ticket = ticketRepository.getReferenceById(id);
        return ResponseEntity.ok(new DatosComentarioTicketId(ticket));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DatosComentarioTicket> actualizar(@RequestBody @Valid DatosActualizarTicket datosActualizar) {
        Usuario autor = usuarioRepository.getReferenceById(datosActualizar.autorId());
        Categoria categoria = categoriaRepository.getReferenceById(datosActualizar.categoriaId());
        Ticket ticket = ticketRepository.getReferenceById(datosActualizar.id());
        ticket.actualizarDatos(datosActualizar, autor, categoria);
        return ResponseEntity.ok( new DatosComentarioTicket(ticket));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Ticket ticket = ticketRepository.getReferenceById(id);
        //ticketRepository.delete(ticket);
        ticket.cerrarTicket();
        return ResponseEntity.noContent().build();
    }
}
