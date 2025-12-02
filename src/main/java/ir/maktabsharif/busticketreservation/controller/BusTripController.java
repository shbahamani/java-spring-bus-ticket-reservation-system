package ir.maktabsharif.busticketreservation.controller;

import ir.maktabsharif.busticketreservation.domain.company.BusTrip;
import ir.maktabsharif.busticketreservation.dto.BusTripResponseDto;
import ir.maktabsharif.busticketreservation.dto.SearchBusTripDto;
import ir.maktabsharif.busticketreservation.dto.UserDto;
import ir.maktabsharif.busticketreservation.mapper.BusTripMapper;
import ir.maktabsharif.busticketreservation.service.BusTripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/v1/bus-trip")
public class BusTripController {

    private BusTripService busTripService;

    @Autowired
    public BusTripController(BusTripService busTripService) {
        this.busTripService = busTripService;
    }

    @GetMapping("/search")
    public String search(@ModelAttribute SearchBusTripDto search, Model model) {
        List<BusTrip> sortedTrips = busTripService.getSortedTrips(search);
        model.addAttribute("sortedTrips", BusTripMapper.toResponseDto(sortedTrips));
        return "home";
    }
}
