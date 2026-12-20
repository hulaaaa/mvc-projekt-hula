package pl.merito.kino.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import pl.merito.kino.model.Film;
import pl.merito.kino.service.FilmService;

@Controller
@RequestMapping("/filmy")
public class FilmController {
    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("filmy", filmService.findAll());
        return "films/list";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        Film film = filmService.getById(id);
        model.addAttribute("film", film);
        model.addAttribute("seanse", filmService.findSeanseByFilmId(id));
        return "films/details";
    }
}
