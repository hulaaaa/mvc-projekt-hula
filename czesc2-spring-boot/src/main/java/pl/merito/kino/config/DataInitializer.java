package pl.merito.kino.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pl.merito.kino.model.Film;
import pl.merito.kino.model.Seans;
import pl.merito.kino.repository.FilmRepository;
import pl.merito.kino.repository.SeansRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Component
public class DataInitializer implements CommandLineRunner {
    private final FilmRepository filmRepository;
    private final SeansRepository seansRepository;

    public DataInitializer(FilmRepository filmRepository, SeansRepository seansRepository) {
        this.filmRepository = filmRepository;
        this.seansRepository = seansRepository;
    }

    @Override
    public void run(String... args) {
        Film diuna = filmRepository.save(new Film("Diuna: Część druga", "Denis Villeneuve", 2024, "science fiction"));
        Film oppenheimer = filmRepository.save(new Film("Oppenheimer", "Christopher Nolan", 2023, "dramat"));
        Film seksmisja = filmRepository.save(new Film("Seksmisja", "Juliusz Machulski", 1983, "komedia"));

        LocalDate dzis = LocalDate.now();
        seansRepository.save(new Seans(diuna, LocalDateTime.of(dzis, LocalTime.of(17, 0)), "Sala 1", 120));
        seansRepository.save(new Seans(diuna, LocalDateTime.of(dzis.plusDays(1), LocalTime.of(20, 30)), "Sala 1", 120));
        seansRepository.save(new Seans(oppenheimer, LocalDateTime.of(dzis, LocalTime.of(19, 45)), "Sala 2", 80));
        seansRepository.save(new Seans(seksmisja, LocalDateTime.of(dzis.plusDays(2), LocalTime.of(18, 15)), "Sala 2", 80));
    }
}
