package com.supporthub.helpdesk.api.repository;

import com.supporthub.helpdesk.api.modelo.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
