package cl.duoc.priscipereira.ticketsapi.ticket.repository;

import cl.duoc.priscipereira.ticketsapi.ticket.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TicketRepository extends JpaRepository<Ticket, Long> {

}