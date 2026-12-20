package pl.merito.kino.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("appName", "Kino");
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("partName", "Spring Boot i Thymeleaf");
        return "index";
    }
}
