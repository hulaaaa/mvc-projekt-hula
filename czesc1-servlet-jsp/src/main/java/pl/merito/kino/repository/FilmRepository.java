package pl.merito.kino.repository;

import pl.merito.kino.model.Film;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class FilmRepository {

    // dane w pamięci – kolekcje bezpieczne dla wielu wątków
    private final Map<Long, Film> filmy = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Film> findAll() {
        return filmy.values().stream()
                .sorted(Comparator.comparing(Film::getId))
                .toList();
    }

    public Optional<Film> findById(Long id) {
        return id == null ? Optional.empty() : Optional.ofNullable(filmy.get(id));
    }

    public Film save(Film film) {
        if (film.getId() == null) {
            film.setId(nextId.getAndIncrement());
        }
        filmy.put(film.getId(), film);
        return film;
    }

    public void deleteById(Long id) {
        filmy.remove(id);
    }
}
