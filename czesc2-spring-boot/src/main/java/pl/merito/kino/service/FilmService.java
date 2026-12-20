package pl.merito.kino.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pl.merito.kino.model.Film;
import pl.merito.kino.model.Seans;
import pl.merito.kino.repository.FilmRepository;
import pl.merito.kino.repository.SeansRepository;

import java.util.List;

@Service
public class FilmService {
    private final FilmRepository filmRepository;
    private final SeansRepository seansRepository;

    public FilmService(FilmRepository filmRepository, SeansRepository seansRepository) {
        this.filmRepository = filmRepository;
        this.seansRepository = seansRepository;
    }

    public List<Film> findAll() {
        return filmRepository.findAll();
    }

    public Film getById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Nie znaleziono filmu o id " + id));
    }

    public List<Seans> findSeanseByFilmId(Long filmId) {
        return seansRepository.findByFilmId(filmId);
    }
}
