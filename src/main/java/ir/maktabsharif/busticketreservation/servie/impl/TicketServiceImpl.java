package ir.maktabsharif.busticketreservation.servie.impl;

import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import ir.maktabsharif.busticketreservation.repository.TicketRepository;
import ir.maktabsharif.busticketreservation.servie.TicketService;
import ir.maktabsharif.busticketreservation.servie.base.BaseServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class TicketServiceImpl extends BaseServiceImpl<Ticket, Long, TicketRepository> implements TicketService {

    public TicketServiceImpl(TicketRepository repository) {
        super(repository);
    }

    @Override
    public Ticket update(Ticket ticket) {
        return null;
    }
}
