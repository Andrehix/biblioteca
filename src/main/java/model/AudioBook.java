package model;

public class AudioBook extends Carte {
    private int durataMinute;
    private String narator;

    public AudioBook() {}

    public AudioBook(int id, String titlu, Autor autor, Categorie categorie, int anPublicare, String isbn, int nrExemplare, int exemplareDisponibile, int durataMinute, String narator) {
        super(id, titlu, autor, categorie, anPublicare, isbn, nrExemplare, exemplareDisponibile);
        this.durataMinute = durataMinute;
        this.narator = narator;
    }

    public int getDurataMinute() { return durataMinute; }
    public void setDurataMinute(int durataMinute) { this.durataMinute = durataMinute; }
    public String getNarator() { return narator; }
    public void setNarator(String narator) { this.narator = narator; }

    @Override
    public String afiseaza() {
        return super.afiseaza() + " [AudioBook " + durataMinute + " min, narator: " + narator + "]";
    }
}
