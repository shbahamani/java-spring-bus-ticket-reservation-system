package ir.maktabsharif.busticketreservation.servie;

import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import ir.maktabsharif.busticketreservation.repository.TicketRepository;
import ir.maktabsharif.busticketreservation.servie.base.BaseService;

public interface TicketService extends BaseService<Ticket, Long, TicketRepository> {
}
