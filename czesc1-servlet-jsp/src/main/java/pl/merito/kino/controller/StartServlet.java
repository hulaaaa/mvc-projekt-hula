package pl.merito.kino.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.merito.kino.repository.SeansRepository;

import java.io.IOException;

@WebServlet("/start")
public class StartServlet extends HttpServlet {

    private SeansRepository seanse;

    @Override
    public void init() {
        seanse = (SeansRepository) getServletContext().getAttribute("seansRepository");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // repertuar pochodzi teraz z modelu, a nie z tablicy w servlecie
        req.setAttribute("seanse", seanse.findAll());
        req.getRequestDispatcher("/WEB-INF/views/start.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String imie = req.getParameter("imie");
        String film = req.getParameter("film");

        if (imie == null || imie.isBlank()) {
            imie = "nieznajomy";
        }

        req.setAttribute("imie", imie);
        req.setAttribute("wybranyFilm", film);
        req.getRequestDispatcher("/WEB-INF/views/start-result.jsp").forward(req, resp);
    }
}
