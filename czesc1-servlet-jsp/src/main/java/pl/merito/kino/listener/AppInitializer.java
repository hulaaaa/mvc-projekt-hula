package pl.merito.kino.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import pl.merito.kino.model.Film;
import pl.merito.kino.model.Seans;
import pl.merito.kino.repository.FilmRepository;
import pl.merito.kino.repository.SeansRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@WebListener   // uruchamiany raz, przy starcie aplikacji
public class AppInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        FilmRepository filmy = new FilmRepository();
        SeansRepository seanse = new SeansRepository();

        // dane przykładowe
        Film diuna = filmy.save(new Film("Diuna: Część druga", "Denis Villeneuve", 2024, "science fiction"));
        Film oppenheimer = filmy.save(new Film("Oppenheimer", "Christopher Nolan", 2023, "dramat"));
        Film seksmisja = filmy.save(new Film("Seksmisja", "Juliusz Machulski", 1983, "komedia"));

        // seanse na najbliższe dni, żeby repertuar zawsze był aktualny
        LocalDate dzis = LocalDate.now();
        seanse.save(new Seans(diuna, LocalDateTime.of(dzis, LocalTime.of(17, 0)), "Sala 1", 120));
        seanse.save(new Seans(diuna, LocalDateTime.of(dzis.plusDays(1), LocalTime.of(20, 30)), "Sala 1", 120));
        seanse.save(new Seans(oppenheimer, LocalDateTime.of(dzis, LocalTime.of(19, 45)), "Sala 2", 80));
        seanse.save(new Seans(seksmisja, LocalDateTime.of(dzis.plusDays(2), LocalTime.of(18, 15)), "Sala 2", 80));

        // repozytoria wspólne dla całej aplikacji (zasięg application)
        ServletContext ctx = event.getServletContext();
        ctx.setAttribute("filmRepository", filmy);
        ctx.setAttribute("seansRepository", seanse);
    }
}
