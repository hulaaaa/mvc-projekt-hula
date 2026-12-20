package pl.merito.kino.repository;

import pl.merito.kino.model.Seans;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class SeansRepository {

    private final Map<Long, Seans> seanse = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Seans> findAll() {
        return seanse.values().stream()
                .sorted(Comparator.comparing(Seans::getTermin))
                .toList();
    }

    public List<Seans> findByFilmId(Long filmId) {
        return seanse.values().stream()
                .filter(s -> s.getFilm().getId().equals(filmId))
                .sorted(Comparator.comparing(Seans::getTermin))
                .toList();
    }

    public long countByFilmId(Long filmId) {
        return seanse.values().stream()
                .filter(s -> s.getFilm().getId().equals(filmId))
                .count();
    }

    public void deleteByFilmId(Long filmId) {
        if (filmId == null) {
            return;
        }
        seanse.entrySet().removeIf(entry -> entry.getValue().getFilm() != null
                && filmId.equals(entry.getValue().getFilm().getId()));
    }

    public Optional<Seans> findById(Long id) {
        return id == null ? Optional.empty() : Optional.ofNullable(seanse.get(id));
    }

    public Seans save(Seans seans) {
        if (seans.getId() == null) {
            seans.setId(nextId.getAndIncrement());
        }
        seanse.put(seans.getId(), seans);
        return seans;
    }
}
