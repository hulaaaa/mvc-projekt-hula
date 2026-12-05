package pl.merito.kino.model;

import java.time.Year;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class FilmValidator {

    public static final List<String> GATUNKI =
            List.of("dramat", "komedia", "science fiction", "thriller", "animacja", "dokument");

    private FilmValidator() { }

    public static Map<String, String> validate(String tytul, String rezyser, String rok, String gatunek) {
        Map<String, String> bledy = new LinkedHashMap<>();
        if (tytul == null || tytul.isBlank()) {
            bledy.put("tytul", "Tytuł jest wymagany.");
        } else if (tytul.trim().length() > 100) {
            bledy.put("tytul", "Tytuł może mieć najwyżej 100 znaków.");
        }
        if (rezyser == null || rezyser.isBlank()) {
            bledy.put("rezyser", "Reżyser jest wymagany.");
        }
        if (rok == null || rok.isBlank()) {
            bledy.put("rok", "Rok produkcji jest wymagany.");
        } else {
            try {
                int y = Integer.parseInt(rok.trim());
                int teraz = Year.now().getValue();
                if (y < 1895 || y > teraz) {
                    bledy.put("rok", "Rok produkcji musi być z zakresu 1895–" + teraz + ".");
                }
            } catch (NumberFormatException e) {
                bledy.put("rok", "Rok produkcji musi być liczbą.");
            }
        }
        if (gatunek == null || !GATUNKI.contains(gatunek)) {
            bledy.put("gatunek", "Wybierz gatunek z listy.");
        }
        return bledy;
    }
}
