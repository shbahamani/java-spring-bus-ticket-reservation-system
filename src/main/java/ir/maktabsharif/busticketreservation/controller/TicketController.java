package ir.maktabsharif.busticketreservation.controller;

import ir.maktabsharif.busticketreservation.domain.ticketing.Purchase;
import ir.maktabsharif.busticketreservation.domain.ticketing.Ticket;
import ir.maktabsharif.busticketreservation.domain.user.UserEntity;
import ir.maktabsharif.busticketreservation.service.TicketService;
import ir.maktabsharif.busticketreservation.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/api/v1/ticket")
public class TicketController {

    private final TicketService ticketService;
    private final UserService userService;

    @Autowired
    public TicketController(TicketService ticketService, UserService userService) {
        this.ticketService = ticketService;
        this.userService = userService;
    }

    @GetMapping
    public String getTicket(Model model, Authentication authentication) {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        UserEntity userEntity = userService.getUserByUsername(userDetails.getUsername());
        List<Ticket> ticketsByUsername = ticketService.getTicketsByUsername(userDetails.getUsername());
        model.addAttribute("tickets", ticketsByUsername);
        return "reserved-tickets";
    }

    @GetMapping("/{id}")
    public String getTicket(Model model,
                            Authentication authentication,
                            @PathVariable Long id,
                            @RequestParam(defaultValue = "") String action) {
        if (action.equals("delete")) {
            ticketService.delete(id);
            return "redirect:/api/v1/ticket";
        }
        Ticket ticketById = ticketService.findById(id);
        model.addAttribute("ticket", ticketById);
        return "specific-ticket";
    }
}
