package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Autor implements Afisabil {
    private int id;
    private String nume;
    private String nationalitate;
    private int anNastere;
    private List<Carte> carti;

    public Autor() {
        this.carti = new ArrayList<>();
    }

    public Autor(int id, String nume, String nationalitate, int anNastere) {
        this.id = id;
        this.nume = nume;
        this.nationalitate = nationalitate;
        this.anNastere = anNastere;
        this.carti = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }
    public String getNationalitate() { return nationalitate; }
    public void setNationalitate(String nationalitate) { this.nationalitate = nationalitate; }
    public int getAnNastere() { return anNastere; }
    public void setAnNastere(int anNastere) { this.anNastere = anNastere; }
    public List<Carte> getCarti() { return carti; }
    public void setCarti(List<Carte> carti) { this.carti = carti; }

    @Override
    public String afiseaza() {
        return "Autor: " + nume + " (" + nationalitate + ", " + anNastere + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Autor autor = (Autor) o;
        return id == autor.id;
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
