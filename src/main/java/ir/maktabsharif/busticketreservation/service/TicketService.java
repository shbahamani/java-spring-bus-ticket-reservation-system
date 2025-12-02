package ir.maktabsharif.busticketreservation.service;

import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import ir.maktabsharif.busticketreservation.repository.TicketRepository;
import ir.maktabsharif.busticketreservation.service.base.BaseService;

import java.util.List;

public interface TicketService extends BaseService<Ticket, Long, TicketRepository> {

    List<Ticket> getTicketsByUsername(String username);
}
