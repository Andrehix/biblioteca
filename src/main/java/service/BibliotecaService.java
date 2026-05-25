package service;

import audit.AuditService;
import model.*;
import repository.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class BibliotecaService {
    private final CarteRepository carteRepository;
    private final AutorRepository autorRepository;
    private final UtilizatorRepository utilizatorRepository;
    private final ImprumutRepository imprumutRepository;
    private final RecenzieRepository recenzieRepository;
    private final RezervareRepository rezervareRepository;
    private final AuditService auditService;

    public BibliotecaService() {
        this.carteRepository = new CarteRepository();
        this.autorRepository = new AutorRepository();
        this.utilizatorRepository = new UtilizatorRepository();
        this.imprumutRepository = new ImprumutRepository();
        this.recenzieRepository = new RecenzieRepository();
        this.rezervareRepository = new RezervareRepository();
        this.auditService = AuditService.getInstance();
    }

    public void adaugaCarte(Carte carte) {
        if (carte.getTitlu() == null || carte.getTitlu().isBlank()) {
            throw new IllegalArgumentException("Titlul cartii nu poate fi gol.");
        }
        carteRepository.adauga(carte);
        auditService.logAction("adaugaCarte");
    }

    public void adaugaAutor(Autor autor) {
        if (autor.getNume() == null || autor.getNume().isBlank()) {
            throw new IllegalArgumentException("Numele autorului nu poate fi gol.");
        }
        autorRepository.adauga(autor);
        auditService.logAction("adaugaAutor");
    }

    public void adaugaUtilizator(Utilizator utilizator) {
        if (utilizator.getNume() == null || utilizator.getNume().isBlank()) {
            throw new IllegalArgumentException("Numele utilizatorului nu poate fi gol.");
        }
        if (utilizator.getEmail() == null || !utilizator.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email invalid.");
        }
        utilizatorRepository.adauga(utilizator);
        auditService.logAction("adaugaUtilizator");
    }

    public void adaugaImprumut(Imprumut imprumut) {
        Carte carte = imprumut.getCarte();
        if (carte == null) {
            throw new IllegalArgumentException("Cartea nu exista.");
        }
        if (carte.getExemplareDisponibile() <= 0) {
            throw new IllegalArgumentException("Nu exista exemplare disponibile pentru cartea: " + carte.getTitlu());
        }
        carte.setExemplareDisponibile(carte.getExemplareDisponibile() - 1);
        carteRepository.update(carte);
        imprumutRepository.adauga(imprumut);
        auditService.logAction("adaugaImprumut");
    }

    public void adaugaRecenzie(Recenzie recenzie) {
        if (recenzie.getRating() < 1 || recenzie.getRating() > 5) {
            throw new IllegalArgumentException("Ratingul trebuie sa fie intre 1 si 5.");
        }
        recenzieRepository.adauga(recenzie);
        auditService.logAction("adaugaRecenzie");
    }

    public void adaugaRezervare(Rezervare rezervare) {
        rezervareRepository.adauga(rezervare);
        auditService.logAction("adaugaRezervare");
    }

    public void returneazaImprumut(int idImprumut) {
        Imprumut imprumut = imprumutRepository.findById(idImprumut);
        if (imprumut == null) {
            throw new IllegalArgumentException("Imprumutul nu exista.");
        }
        if (imprumut.getStatus() == StatusImprumut.RETURNAT) {
            throw new IllegalArgumentException("Cartea a fost deja returnata.");
        }
        imprumut.setStatus(StatusImprumut.RETURNAT);
        imprumut.setDataReturnare(LocalDate.now());
        imprumutRepository.update(imprumut);

        Carte carte = imprumut.getCarte();
        carte.setExemplareDisponibile(carte.getExemplareDisponibile() + 1);
        carteRepository.update(carte);
        auditService.logAction("returneazaImprumut");
    }

    public List<Carte> cautaCartiDupaTitlu(String titlu) {
        auditService.logAction("cautaCartiDupaTitlu");
        return carteRepository.findAll().stream()
                .filter(c -> c.getTitlu().toLowerCase().contains(titlu.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Carte> cautaCartiDupaAutor(String numeAutor) {
        auditService.logAction("cautaCartiDupaAutor");
        return carteRepository.findAll().stream()
                .filter(c -> c.getAutor() != null && c.getAutor().getNume().toLowerCase().contains(numeAutor.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Carte> filtreazaCartiDupaCategorie(Categorie categorie) {
        auditService.logAction("filtreazaCartiDupaCategorie");
        return carteRepository.findAll().stream()
                .filter(c -> c.getCategorie() == categorie)
                .collect(Collectors.toList());
    }

    public Map<Categorie, List<Carte>> grupeazaCartiPeCategorii() {
        auditService.logAction("grupeazaCartiPeCategorii");
        return carteRepository.findAll().stream()
                .collect(Collectors.groupingBy(Carte::getCategorie));
    }

    public Map<Categorie, Long> raportCartiPeCategorii() {
        auditService.logAction("raportCartiPeCategorii");
        return carteRepository.findAll().stream()
                .collect(Collectors.groupingBy(Carte::getCategorie, Collectors.counting()));
    }

    public List<Carte> getTopCartiDupaRecenzii(int limita) {
        auditService.logAction("getTopCartiDupaRecenzii");
        Map<Integer, Double> medii = recenzieRepository.findAll().stream()
                .collect(Collectors.groupingBy(r -> r.getCarte().getId(), Collectors.averagingInt(Recenzie::getRating)));
        return carteRepository.findAll().stream()
                .filter(c -> medii.containsKey(c.getId()))
                .sorted((a, b) -> Double.compare(medii.get(b.getId()), medii.get(a.getId())))
                .limit(limita)
                .collect(Collectors.toList());
    }

    public List<Imprumut> getImprumuturiActive() {
        auditService.logAction("getImprumuturiActive");
        return imprumutRepository.findAll().stream()
                .filter(i -> i.getStatus() == StatusImprumut.ACTIV)
                .collect(Collectors.toList());
    }

    public List<Imprumut> getImprumuturiIntarziate() {
        auditService.logAction("getImprumuturiIntarziate");
        LocalDate azi = LocalDate.now();
        return imprumutRepository.findAll().stream()
                .filter(i -> i.getStatus() == StatusImprumut.ACTIV && i.getDataScadenta().isBefore(azi))
                .collect(Collectors.toList());
    }

    public double getMedieRatingCarte(int idCarte) {
        auditService.logAction("getMedieRatingCarte");
        return recenzieRepository.findAll().stream()
                .filter(r -> r.getCarte().getId() == idCarte)
                .mapToInt(Recenzie::getRating)
                .average()
                .orElse(0.0);
    }

    public List<Autor> getAllAutori() {
        auditService.logAction("getAllAutori");
        return autorRepository.findAll();
    }

    public List<Utilizator> getAllUtilizatori() {
        auditService.logAction("getAllUtilizatori");
        return utilizatorRepository.findAll();
    }

    public List<Carte> getAllCarti() {
        auditService.logAction("getAllCarti");
        return carteRepository.findAll();
    }

    public List<Imprumut> getAllImprumuturi() {
        auditService.logAction("getAllImprumuturi");
        return imprumutRepository.findAll();
    }

    public List<Recenzie> getAllRecenzii() {
        auditService.logAction("getAllRecenzii");
        return recenzieRepository.findAll();
    }

    public List<Rezervare> getAllRezervari() {
        auditService.logAction("getAllRezervari");
        return rezervareRepository.findAll();
    }

    public void stergeCarte(int id) {
        carteRepository.sterge(id);
        auditService.logAction("stergeCarte");
    }

    public void stergeAutor(int id) {
        autorRepository.sterge(id);
        auditService.logAction("stergeAutor");
    }

    public void stergeUtilizator(int id) {
        utilizatorRepository.sterge(id);
        auditService.logAction("stergeUtilizator");
    }

    public void stergeImprumut(int id) {
        imprumutRepository.sterge(id);
        auditService.logAction("stergeImprumut");
    }

    public void stergeRecenzie(int id) {
        recenzieRepository.sterge(id);
        auditService.logAction("stergeRecenzie");
    }

    public void stergeRezervare(int id) {
        rezervareRepository.sterge(id);
        auditService.logAction("stergeRezervare");
    }

    public Autor findAutorById(int id) {
        return autorRepository.findById(id);
    }

    public Carte findCarteById(int id) {
        return carteRepository.findById(id);
    }

    public Utilizator findUtilizatorById(int id) {
        return utilizatorRepository.findById(id);
    }
}
