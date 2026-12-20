package pl.merito.kino.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.merito.kino.service.FilmService;

import java.time.LocalDate;

@Controller
public class HomeController {

    private final FilmService filmService;

    public HomeController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("appName", "Kino");
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("partName", "Spring Boot i Thymeleaf");
        model.addAttribute("filmsCount", filmService.findAll().size());
        return "index";
    }
}
