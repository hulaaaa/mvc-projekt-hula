package pl.merito.kino.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pl.merito.kino.model.Film;
import pl.merito.kino.model.FilmValidator;
import pl.merito.kino.repository.FilmRepository;
import pl.merito.kino.repository.SeansRepository;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

// jeden kontroler zastępuje FilmFormServlet i FilmDodanyServlet z etapów 2–3
@WebServlet(urlPatterns = {"/filmy", "/filmy/szczegoly", "/filmy/add"})
public class FilmController extends HttpServlet {

    private FilmRepository filmy;
    private SeansRepository seanse;

    @Override
    public void init() {
        filmy = (FilmRepository) getServletContext().getAttribute("filmRepository");
        seanse = (SeansRepository) getServletContext().getAttribute("seansRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        switch (req.getServletPath()) {
            case "/filmy" -> list(req, resp);
            case "/filmy/szczegoly" -> details(req, resp);
            case "/filmy/add" -> showForm(req, resp);
            default -> resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if ("/filmy/add".equals(req.getServletPath())) {
            add(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("filmy", filmy.findAll());       // 1. dane z MODELU
        forward("films/list", req, resp);                 // 2. przekazanie do WIDOKU
    }

    private void details(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Optional<Film> film = parseId(req.getParameter("id")).flatMap(filmy::findById);
        if (film.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono filmu");
            return;
        }
        req.setAttribute("film", film.get());
        req.setAttribute("seanse", seanse.findByFilmId(film.get().getId()));
        forward("films/details", req, resp);
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("gatunki", FilmValidator.GATUNKI);
        forward("films/form", req, resp);
    }

    private void add(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String tytul = req.getParameter("tytul");
        String rezyser = req.getParameter("rezyser");
        String rok = req.getParameter("rok");
        String gatunek = req.getParameter("gatunek");

        Map<String, String> bledy = FilmValidator.validate(tytul, rezyser, rok, gatunek);
        if (!bledy.isEmpty()) {
            req.setAttribute("bledy", bledy);
            showForm(req, resp);
            return;
        }

        Film film = filmy.save(new Film(tytul.trim(), rezyser.trim(), Integer.parseInt(rok.trim()), gatunek));

        // licznik filmów dodanych w sesji (stopka) – zostaje z etapu 3
        HttpSession session = req.getSession();
        Integer liczba = (Integer) session.getAttribute("liczbaDodanych");
        session.setAttribute("liczbaDodanych", liczba == null ? 1 : liczba + 1);

        // Post/Redirect/Get: po zapisie przejście na stronę nowego filmu
        resp.sendRedirect(req.getContextPath() + "/filmy/szczegoly?id=" + film.getId());
    }

    private Optional<Long> parseId(String value) {
        try {
            return Optional.of(Long.valueOf(value));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    private void forward(String view, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp").forward(req, resp);
    }
}
