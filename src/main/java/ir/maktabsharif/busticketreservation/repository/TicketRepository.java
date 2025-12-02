package ir.maktabsharif.busticketreservation.repository;

import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket,Long> {

    List<Ticket> findByPurchase_User_Username(String username);

}
