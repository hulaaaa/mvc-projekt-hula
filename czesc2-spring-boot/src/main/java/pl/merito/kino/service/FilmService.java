package pl.merito.kino.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pl.merito.kino.model.Film;
import pl.merito.kino.model.FilmForm;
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

    public List<Film> search(String query, String gatunek) {
        return filmRepository.search(query, gatunek);
    }

    public Film getById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Nie znaleziono filmu o id " + id));
    }

    public List<Seans> findSeanseByFilmId(Long filmId) {
        return seansRepository.findByFilmId(filmId);
    }

    public Film create(FilmForm form) {
        Film film = new Film();
        apply(form, film);
        return filmRepository.save(film);
    }

    public Film update(Long id, FilmForm form) {
        Film film = getById(id);
        apply(form, film);
        return filmRepository.save(film);
    }

    public void delete(Long id) {
        getById(id);
        seansRepository.deleteByFilmId(id);
        filmRepository.deleteById(id);
    }

    private void apply(FilmForm form, Film film) {
        film.setTytul(form.getTytul().trim());
        film.setRezyser(form.getRezyser().trim());
        film.setRok(form.getRok());
        film.setGatunek(form.getGatunek());
    }
}
