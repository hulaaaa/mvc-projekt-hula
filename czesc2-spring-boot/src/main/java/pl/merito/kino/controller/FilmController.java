package pl.merito.kino.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pl.merito.kino.model.Film;
import pl.merito.kino.model.FilmForm;
import pl.merito.kino.service.FilmService;

@Controller
@RequestMapping("/filmy")
public class FilmController {
    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String q,
                       @RequestParam(required = false) String gatunek,
                       Model model) {
        model.addAttribute("filmy", filmService.search(q, gatunek));
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("wybranyGatunek", gatunek == null ? "" : gatunek);
        addGenres(model);
        return "films/list";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        addFilmDetails(model, id);
        return "films/details";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("filmForm", new FilmForm());
        return showForm(model, null);
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("filmForm") FilmForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return showForm(model, null);
        }
        Film film = filmService.create(form);
        redirect.addFlashAttribute("message", "Dodano film „" + film.getTytul() + "”.");
        return "redirect:/filmy";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("filmForm", new FilmForm(filmService.getById(id)));
        return showForm(model, id);
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("filmForm") FilmForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return showForm(model, id);
        }
        Film film = filmService.update(id, form);
        redirect.addFlashAttribute("message", "Zapisano zmiany filmu „" + film.getTytul() + "”.");
        return "redirect:/filmy/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        filmService.delete(id);
        redirect.addFlashAttribute("message", "Usunięto film wraz z powiązanymi seansami.");
        return "redirect:/filmy";
    }

    private String showForm(Model model, Long filmId) {
        model.addAttribute("filmId", filmId);
        addGenres(model);
        return "films/form";
    }

    private void addGenres(Model model) {
        model.addAttribute("gatunki", FilmForm.GATUNKI);
    }

    private void addFilmDetails(Model model, Long id) {
        Film film = filmService.getById(id);
        model.addAttribute("film", film);
        model.addAttribute("seanse", filmService.findSeanseByFilmId(id));
    }
}
