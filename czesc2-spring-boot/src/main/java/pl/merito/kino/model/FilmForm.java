package pl.merito.kino.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class FilmForm {
    public static final List<String> GATUNKI =
            List.of("dramat", "komedia", "science fiction", "thriller", "animacja", "dokument");

    @NotBlank(message = "Tytuł jest wymagany.")
    @Size(max = 100, message = "Tytuł może mieć najwyżej 100 znaków.")
    private String tytul;

    @NotBlank(message = "Reżyser jest wymagany.")
    private String rezyser;

    @NotNull(message = "Rok produkcji jest wymagany.")
    @Min(value = 1895, message = "Rok produkcji nie może być wcześniejszy niż 1895.")
    @Max(value = 2100, message = "Rok produkcji musi być nie późniejszy niż 2100.")
    private Integer rok;

    @NotBlank(message = "Wybierz gatunek.")
    private String gatunek;

    public FilmForm() { }

    public FilmForm(Film film) {
        this.tytul = film.getTytul();
        this.rezyser = film.getRezyser();
        this.rok = film.getRok();
        this.gatunek = film.getGatunek();
    }

    public String getTytul() { return tytul; }
    public void setTytul(String tytul) { this.tytul = tytul; }
    public String getRezyser() { return rezyser; }
    public void setRezyser(String rezyser) { this.rezyser = rezyser; }
    public Integer getRok() { return rok; }
    public void setRok(Integer rok) { this.rok = rok; }
    public String getGatunek() { return gatunek; }
    public void setGatunek(String gatunek) { this.gatunek = gatunek; }
}
