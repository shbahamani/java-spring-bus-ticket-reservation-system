package ir.maktabsharif.busticketreservation.controller;

import ir.maktabsharif.busticketreservation.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {

    private final CityRepository cityRepository;

    @Autowired
    public HomeController(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @GetMapping
    public String home(Model model) {
        model.addAttribute("cities", cityRepository.findAll());
        return "home";
    }
}
