package model;

import java.time.LocalDate;
import java.util.Objects;

public class Rezervare implements Afisabil {
    private int id;
    private Utilizator utilizator;
    private Carte carte;
    private LocalDate dataRezervare;
    private LocalDate dataExpirare;
    private boolean activa;

    public Rezervare() {}

    public Rezervare(int id, Utilizator utilizator, Carte carte, LocalDate dataRezervare, LocalDate dataExpirare, boolean activa) {
        this.id = id;
        this.utilizator = utilizator;
        this.carte = carte;
        this.dataRezervare = dataRezervare;
        this.dataExpirare = dataExpirare;
        this.activa = activa;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Utilizator getUtilizator() { return utilizator; }
    public void setUtilizator(Utilizator utilizator) { this.utilizator = utilizator; }
    public Carte getCarte() { return carte; }
    public void setCarte(Carte carte) { this.carte = carte; }
    public LocalDate getDataRezervare() { return dataRezervare; }
    public void setDataRezervare(LocalDate dataRezervare) { this.dataRezervare = dataRezervare; }
    public LocalDate getDataExpirare() { return dataExpirare; }
    public void setDataExpirare(LocalDate dataExpirare) { this.dataExpirare = dataExpirare; }
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    @Override
    public String afiseaza() {
        return "Rezervare #" + id + ": " + (utilizator != null ? utilizator.getNume() : "?") + " -> " + (carte != null ? carte.getTitlu() : "?") + (activa ? " [ACTIVA]" : " [EXPIRATA]");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Rezervare rezervare = (Rezervare) o;
        return id == rezervare.id;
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
