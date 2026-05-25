package model;

import java.util.Objects;

public class Carte implements Afisabil {
    private int id;
    private String titlu;
    private Autor autor;
    private Categorie categorie;
    private int anPublicare;
    private String isbn;
    private int nrExemplare;
    private int exemplareDisponibile;

    public Carte() {}

    public Carte(int id, String titlu, Autor autor, Categorie categorie, int anPublicare, String isbn, int nrExemplare, int exemplareDisponibile) {
        this.id = id;
        this.titlu = titlu;
        this.autor = autor;
        this.categorie = categorie;
        this.anPublicare = anPublicare;
        this.isbn = isbn;
        this.nrExemplare = nrExemplare;
        this.exemplareDisponibile = exemplareDisponibile;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitlu() { return titlu; }
    public void setTitlu(String titlu) { this.titlu = titlu; }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
    public int getAnPublicare() { return anPublicare; }
    public void setAnPublicare(int anPublicare) { this.anPublicare = anPublicare; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public int getNrExemplare() { return nrExemplare; }
    public void setNrExemplare(int nrExemplare) { this.nrExemplare = nrExemplare; }
    public int getExemplareDisponibile() { return exemplareDisponibile; }
    public void setExemplareDisponibile(int exemplareDisponibile) { this.exemplareDisponibile = exemplareDisponibile; }

    @Override
    public String afiseaza() {
        return "Carte: " + titlu + " de " + (autor != null ? autor.getNume() : "necunoscut") + " [" + categorie + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Carte carte = (Carte) o;
        return id == carte.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return afiseaza();
    }
}
