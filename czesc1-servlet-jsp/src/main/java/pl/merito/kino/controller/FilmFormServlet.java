package pl.merito.kino.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.Year;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet("/filmy/add")
public class FilmFormServlet extends HttpServlet {

    private static final String FORM_VIEW = "/WEB-INF/views/films/form.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher(FORM_VIEW).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String tytul = trim(req.getParameter("tytul"));
        String rezyser = trim(req.getParameter("rezyser"));
        String rok = trim(req.getParameter("rok"));

        Map<String, String> bledy = new LinkedHashMap<>();
        if (tytul.isEmpty()) {
            bledy.put("tytul", "Tytuł jest wymagany.");
        }
        if (rezyser.isEmpty()) {
            bledy.put("rezyser", "Reżyser jest wymagany.");
        }
        if (rok.isEmpty()) {
            bledy.put("rok", "Rok produkcji jest wymagany.");
        } else {
            try {
                int y = Integer.parseInt(rok);
                int teraz = Year.now().getValue();
                if (y < 1895 || y > teraz) {
                    bledy.put("rok", "Rok produkcji musi być z zakresu 1895–" + teraz + ".");
                }
            } catch (NumberFormatException e) {
                bledy.put("rok", "Rok produkcji musi być liczbą.");
            }
        }

        if (!bledy.isEmpty()) {
            req.setAttribute("bledy", bledy);
            req.getRequestDispatcher(FORM_VIEW).forward(req, resp);
            return;
        }

        HttpSession session = req.getSession();
        Integer liczbaDodanych = (Integer) session.getAttribute("liczbaDodanych");
        session.setAttribute("liczbaDodanych", liczbaDodanych == null ? 1 : liczbaDodanych + 1);
        session.setAttribute("ostatniTytul", tytul);
        session.setAttribute("ostatniRezyser", rezyser);
        session.setAttribute("ostatniRok", rok);
        resp.sendRedirect(req.getContextPath() + "/filmy/dodany");
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }

}
