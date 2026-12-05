package pl.merito.kino.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Seans {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private Long id;
    private Film film;              // relacja: seans dotyczy jednego filmu (N:1)
    private LocalDateTime termin;
    private String sala;
    private int liczbaMiejsc;

    public Seans() { }

    public Seans(Film film, LocalDateTime termin, String sala, int liczbaMiejsc) {
        this.film = film;
        this.termin = termin;
        this.sala = sala;
        this.liczbaMiejsc = liczbaMiejsc;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
    public LocalDateTime getTermin() { return termin; }
    public void setTermin(LocalDateTime termin) { this.termin = termin; }
    public String getSala() { return sala; }
    public void setSala(String sala) { this.sala = sala; }
    public int getLiczbaMiejsc() { return liczbaMiejsc; }
    public void setLiczbaMiejsc(int liczbaMiejsc) { this.liczbaMiejsc = liczbaMiejsc; }

    // EL nie formatuje LocalDateTime, więc model udostępnia gotowy tekst
    public String getTerminTekst() {
        return termin == null ? "" : termin.format(FORMAT);
    }
}
