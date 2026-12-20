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
@WebServlet(urlPatterns = {"/filmy", "/filmy/szczegoly", "/filmy/add", "/filmy/edit", "/filmy/delete"})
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
            case "/filmy/edit" -> showEditForm(req, resp);
            default -> resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        switch (req.getServletPath()) {
            case "/filmy/add" -> add(req, resp);
            case "/filmy/edit" -> edit(req, resp);
            case "/filmy/delete" -> delete(req, resp);
            default -> resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String query = req.getParameter("q");
        String gatunek = req.getParameter("gatunek");
        req.setAttribute("filmy", filmy.search(query, gatunek));
        req.setAttribute("q", query == null ? "" : query);
        req.setAttribute("wybranyGatunek", gatunek == null ? "" : gatunek);
        req.setAttribute("gatunki", FilmValidator.GATUNKI);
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

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Optional<Film> film = parseId(req.getParameter("id")).flatMap(filmy::findById);
        if (film.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono filmu");
            return;
        }
        req.setAttribute("film", film.get());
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
            req.setAttribute("formTytul", tytul);
            req.setAttribute("formRezyser", rezyser);
            req.setAttribute("formRok", rok);
            req.setAttribute("formGatunek", gatunek);
            req.setAttribute("formSubmitted", true);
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

    private void edit(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Optional<Film> existing = parseId(req.getParameter("id")).flatMap(filmy::findById);
        if (existing.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono filmu");
            return;
        }
        if (!saveValidatedFilm(req, resp, existing.get())) {
            return;
        }
        req.getSession().setAttribute("komunikat", "Film został zaktualizowany.");
        resp.sendRedirect(req.getContextPath() + "/filmy/szczegoly?id=" + existing.get().getId());
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Optional<Long> id = parseId(req.getParameter("id"));
        if (id.isEmpty() || filmy.findById(id.get()).isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono filmu");
            return;
        }
        seanse.deleteByFilmId(id.get());
        filmy.deleteById(id.get());
        req.getSession().setAttribute("komunikat", "Film i powiązane seanse zostały usunięte.");
        resp.sendRedirect(req.getContextPath() + "/filmy");
    }

    private boolean saveValidatedFilm(HttpServletRequest req, HttpServletResponse resp, Film film)
            throws ServletException, IOException {
        String tytul = req.getParameter("tytul");
        String rezyser = req.getParameter("rezyser");
        String rok = req.getParameter("rok");
        String gatunek = req.getParameter("gatunek");
        Map<String, String> bledy = FilmValidator.validate(tytul, rezyser, rok, gatunek);
        if (!bledy.isEmpty()) {
            req.setAttribute("bledy", bledy);
            req.setAttribute("film", film);
            req.setAttribute("formTytul", tytul);
            req.setAttribute("formRezyser", rezyser);
            req.setAttribute("formRok", rok);
            req.setAttribute("formGatunek", gatunek);
            req.setAttribute("formSubmitted", true);
            req.setAttribute("gatunki", FilmValidator.GATUNKI);
            forward("films/form", req, resp);
            return false;
        }
        film.setTytul(tytul.trim());
        film.setRezyser(rezyser.trim());
        film.setRok(Integer.parseInt(rok.trim()));
        film.setGatunek(gatunek);
        filmy.save(film);
        return true;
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
