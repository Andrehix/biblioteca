package model;

public class EBook extends Carte {
    private double dimensiuneMB;
    private String format;

    public EBook() {}

    public EBook(int id, String titlu, Autor autor, Categorie categorie, int anPublicare, String isbn, int nrExemplare, int exemplareDisponibile, double dimensiuneMB, String format) {
        super(id, titlu, autor, categorie, anPublicare, isbn, nrExemplare, exemplareDisponibile);
        this.dimensiuneMB = dimensiuneMB;
        this.format = format;
    }

    public double getDimensiuneMB() { return dimensiuneMB; }
    public void setDimensiuneMB(double dimensiuneMB) { this.dimensiuneMB = dimensiuneMB; }
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    @Override
    public String afiseaza() {
        return super.afiseaza() + " [E-Book " + format + ", " + dimensiuneMB + " MB]";
    }
}
