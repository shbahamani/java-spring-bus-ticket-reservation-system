package ir.maktabsharif.busticketreservation.repository;

import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket,Long> {

}
