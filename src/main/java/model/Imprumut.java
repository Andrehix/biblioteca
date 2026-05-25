package model;

import java.time.LocalDate;
import java.util.Objects;

public class Imprumut implements Afisabil {
    private int id;
    private Utilizator utilizator;
    private Carte carte;
    private LocalDate dataImprumut;
    private LocalDate dataScadenta;
    private LocalDate dataReturnare;
    private StatusImprumut status;

    public Imprumut() {}

    public Imprumut(int id, Utilizator utilizator, Carte carte, LocalDate dataImprumut, LocalDate dataScadenta, LocalDate dataReturnare, StatusImprumut status) {
        this.id = id;
        this.utilizator = utilizator;
        this.carte = carte;
        this.dataImprumut = dataImprumut;
        this.dataScadenta = dataScadenta;
        this.dataReturnare = dataReturnare;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Utilizator getUtilizator() { return utilizator; }
    public void setUtilizator(Utilizator utilizator) { this.utilizator = utilizator; }
    public Carte getCarte() { return carte; }
    public void setCarte(Carte carte) { this.carte = carte; }
    public LocalDate getDataImprumut() { return dataImprumut; }
    public void setDataImprumut(LocalDate dataImprumut) { this.dataImprumut = dataImprumut; }
    public LocalDate getDataScadenta() { return dataScadenta; }
    public void setDataScadenta(LocalDate dataScadenta) { this.dataScadenta = dataScadenta; }
    public LocalDate getDataReturnare() { return dataReturnare; }
    public void setDataReturnare(LocalDate dataReturnare) { this.dataReturnare = dataReturnare; }
    public StatusImprumut getStatus() { return status; }
    public void setStatus(StatusImprumut status) { this.status = status; }

    @Override
    public String afiseaza() {
        return "Imprumut #" + id + ": " + (utilizator != null ? utilizator.getNume() : "?") + " -> " + (carte != null ? carte.getTitlu() : "?") + " [" + status + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Imprumut imprumut = (Imprumut) o;
        return id == imprumut.id;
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
