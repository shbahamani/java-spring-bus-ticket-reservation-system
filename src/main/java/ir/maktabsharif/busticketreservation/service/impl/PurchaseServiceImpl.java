package ir.maktabsharif.busticketreservation.service.impl;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.domain.ticketing.Information;
import ir.maktabsharif.busticketreservation.domain.ticketing.Purchase;
import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import ir.maktabsharif.busticketreservation.domain.user.UserEntity;
import ir.maktabsharif.busticketreservation.dto.PurchaseDto;
import ir.maktabsharif.busticketreservation.enums.Gender;
import ir.maktabsharif.busticketreservation.repository.PurchaseRepository;
import ir.maktabsharif.busticketreservation.service.BusTripService;
import ir.maktabsharif.busticketreservation.service.PurchaseService;
import ir.maktabsharif.busticketreservation.service.TicketService;
import ir.maktabsharif.busticketreservation.service.UserService;
import ir.maktabsharif.busticketreservation.service.base.BaseServiceImpl;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class PurchaseServiceImpl extends BaseServiceImpl<Purchase,Long, PurchaseRepository> implements PurchaseService {

    private final BusTripService busTripService;
    private final UserService userService;
    private final TicketService ticketService;

    @Autowired
    public PurchaseServiceImpl(PurchaseRepository repository,
                              BusTripService busTripService,
                              UserService userService,
                              TicketService ticketService) {
        super(repository);
        this.busTripService = busTripService;
        this.userService = userService;
        this.ticketService = ticketService;
    }

    @Override
    public Purchase update(Purchase purchase) {
        return null;
    }

    @Override
    public String addPurchase(PurchaseDto purchaseDto, Authentication authentication) {
        UserDetails user = (UserDetails) authentication.getPrincipal();
        UserEntity userEntity = userService.getUserByUsername(user.getUsername());
        BusTrip trip = busTripService.findById(purchaseDto.tripId());

        Purchase purchase = Purchase.builder()
                .user(userEntity)
                .build();
        purchase = save(purchase);
        Ticket ticket = Ticket.builder()
                .information(new Information(
                        purchaseDto.passengerName(),
                        Gender.valueOf(purchaseDto.gender())))
                .busTrip(trip)
                .purchase(purchase)
                .build();
        ticket = ticketService.save(ticket);

        return ((purchaseDto.gender().equals("MALE"))? "Mr. ":"Ms. ") +
                purchaseDto.passengerName() +
                ", your ticketing was successful!\n" +
                "ticket id = " + ticket.getId();

    }
}
