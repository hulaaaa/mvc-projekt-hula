package pl.merito.kino.exception;

public class FilmNotFoundException extends RuntimeException {
    public FilmNotFoundException(Long id) {
        super("Nie znaleziono filmu o id " + id);
    }
}
