package pl.merito.kino.model;

public class Film {
    private Long id;
    private String tytul;
    private String rezyser;
    private int rok;
    private String gatunek;

    public Film() {
    }

    public Film(String tytul, String rezyser, int rok, String gatunek) {
        this.tytul = tytul;
        this.rezyser = rezyser;
        this.rok = rok;
        this.gatunek = gatunek;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTytul() { return tytul; }
    public void setTytul(String tytul) { this.tytul = tytul; }
    public String getRezyser() { return rezyser; }
    public void setRezyser(String rezyser) { this.rezyser = rezyser; }
    public int getRok() { return rok; }
    public void setRok(int rok) { this.rok = rok; }
    public String getGatunek() { return gatunek; }
    public void setGatunek(String gatunek) { this.gatunek = gatunek; }
}
