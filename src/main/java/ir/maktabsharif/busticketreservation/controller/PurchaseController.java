package ir.maktabsharif.busticketreservation.controller;

import ir.maktabsharif.busticketreservation.dto.PurchaseDto;
import ir.maktabsharif.busticketreservation.service.BusTripService;
import ir.maktabsharif.busticketreservation.service.PurchaseService;
import ir.maktabsharif.busticketreservation.service.TicketService;
import ir.maktabsharif.busticketreservation.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/v1/purchase")
public class PurchaseController {

    private final PurchaseService purchaseService;

    @Autowired
    public PurchaseController(PurchaseService purchaseService) {

        this.purchaseService = purchaseService;
    }

    @PostMapping
    public String addPurchase(@ModelAttribute PurchaseDto purchaseDto,
                              Model model,
                              Authentication authentication) {
        model.addAttribute("message",
                purchaseService.addPurchase(purchaseDto, authentication));
        return "success-ticketing";
    }

    @GetMapping("/buy/{id}")
    public String buyPage(@PathVariable Long id, Model model) {
        model.addAttribute("tripId", id);
        return "ticketing-form";
    }
}
