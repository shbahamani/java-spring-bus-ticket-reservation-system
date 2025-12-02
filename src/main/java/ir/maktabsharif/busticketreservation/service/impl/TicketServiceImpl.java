package ir.maktabsharif.busticketreservation.service.impl;

import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import ir.maktabsharif.busticketreservation.repository.TicketRepository;
import ir.maktabsharif.busticketreservation.service.TicketService;
import ir.maktabsharif.busticketreservation.service.base.BaseServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl extends BaseServiceImpl<Ticket, Long, TicketRepository> implements TicketService {

    public TicketServiceImpl(TicketRepository repository) {
        super(repository);
    }

    @Override
    public Ticket update(Ticket ticket) {
        return null;
    }

    @Override
    public List<Ticket> getTicketsByUsername(String username) {
        return repository.findByPurchase_User_Username(username);
    }
}
