package model;

import java.time.LocalDate;
import java.util.Objects;

public class Recenzie implements Afisabil {
    private int id;
    private Utilizator utilizator;
    private Carte carte;
    private int rating;
    private String comentariu;
    private LocalDate data;

    public Recenzie() {}

    public Recenzie(int id, Utilizator utilizator, Carte carte, int rating, String comentariu, LocalDate data) {
        this.id = id;
        this.utilizator = utilizator;
        this.carte = carte;
        this.rating = rating;
        this.comentariu = comentariu;
        this.data = data;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Utilizator getUtilizator() { return utilizator; }
    public void setUtilizator(Utilizator utilizator) { this.utilizator = utilizator; }
    public Carte getCarte() { return carte; }
    public void setCarte(Carte carte) { this.carte = carte; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getComentariu() { return comentariu; }
    public void setComentariu(String comentariu) { this.comentariu = comentariu; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    @Override
    public String afiseaza() {
        return "Recenzie #" + id + ": " + (utilizator != null ? utilizator.getNume() : "?") + " -> " + (carte != null ? carte.getTitlu() : "?") + " rating: " + rating + "/5";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Recenzie recenzie = (Recenzie) o;
        return id == recenzie.id;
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
