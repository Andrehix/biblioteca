package model;

import java.util.Objects;

public class Utilizator implements Afisabil {
    private int id;
    private String nume;
    private String email;
    private String telefon;
    private String adresa;

    public Utilizator() {}

    public Utilizator(int id, String nume, String email, String telefon, String adresa) {
        this.id = id;
        this.nume = nume;
        this.email = email;
        this.telefon = telefon;
        this.adresa = adresa;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }
    public String getAdresa() { return adresa; }
    public void setAdresa(String adresa) { this.adresa = adresa; }

    @Override
    public String afiseaza() {
        return "Utilizator: " + nume + " (" + email + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Utilizator that = (Utilizator) o;
        return id == that.id;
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
