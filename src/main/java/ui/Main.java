package ui;

import model.*;
import service.BibliotecaService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BibliotecaService service = new BibliotecaService();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            afiseazaMeniu();
            String optiune = scanner.nextLine();
            try {
                switch (optiune) {
                    case "1": adaugaCarte(); break;
                    case "2": adaugaAutor(); break;
                    case "3": adaugaUtilizator(); break;
                    case "4": adaugaImprumut(); break;
                    case "5": adaugaRecenzie(); break;
                    case "6": adaugaRezervare(); break;
                    case "7": returneazaImprumut(); break;
                    case "8": cautaCartiDupaTitlu(); break;
                    case "9": cautaCartiDupaAutor(); break;
                    case "10": filtreazaCartiDupaCategorie(); break;
                    case "11": afiseazaCartiPeCategorii(); break;
                    case "12": afiseazaRaportCategorii(); break;
                    case "13": afiseazaTopCarti(); break;
                    case "14": afiseazaImprumuturiActive(); break;
                    case "15": afiseazaImprumuturiIntarziate(); break;
                    case "16": afiseazaMedieRating(); break;
                    case "17": afiseazaToateCartile(); break;
                    case "18": afiseazaTotiAutorii(); break;
                    case "19": afiseazaTotiUtilizatorii(); break;
                    case "20": stergeCarte(); break;
                    case "21": stergeAutor(); break;
                    case "22": stergeUtilizator(); break;
                    case "0": running = false; break;
                    default: System.out.println("Optiune invalida.");
                }
            } catch (Exception e) {
                System.out.println("Eroare: " + e.getMessage());
            }
        }
        System.out.println("La revedere!");
    }

    private static void afiseazaMeniu() {
        System.out.println("\n===== BIBLIOTECA DIGITALA =====");
        System.out.println("1.  Adauga carte");
        System.out.println("2.  Adauga autor");
        System.out.println("3.  Adauga utilizator");
        System.out.println("4.  Adauga imprumut");
        System.out.println("5.  Adauga recenzie");
        System.out.println("6.  Adauga rezervare");
        System.out.println("7.  Returneaza imprumut");
        System.out.println("8.  Cauta carti dupa titlu");
        System.out.println("9.  Cauta carti dupa autor");
        System.out.println("10. Filtreaza carti dupa categorie");
        System.out.println("11. Afiseaza carti grupate pe categorii");
        System.out.println("12. Raport numar carti pe categorii");
        System.out.println("13. Top carti dupa recenzii");
        System.out.println("14. Afiseaza imprumuturi active");
        System.out.println("15. Afiseaza imprumuturi intarziate");
        System.out.println("16. Afiseaza media rating pentru o carte");
        System.out.println("17. Afiseaza toate cartile");
        System.out.println("18. Afiseaza toti autorii");
        System.out.println("19. Afiseaza toti utilizatorii");
        System.out.println("20. Sterge carte");
        System.out.println("21. Sterge autor");
        System.out.println("22. Sterge utilizator");
        System.out.println("0.  Iesire");
        System.out.print("Alege optiunea: ");
    }

    private static void adaugaCarte() {
        System.out.print("Tip (1=Fizica, 2=EBook, 3=AudioBook): ");
        int tip = Integer.parseInt(scanner.nextLine());
        System.out.print("Titlu: ");
        String titlu = scanner.nextLine();
        System.out.print("ID autor: ");
        int idAutor = Integer.parseInt(scanner.nextLine());
        Autor autor = service.findAutorById(idAutor);
        if (autor == null) { System.out.println("Autor inexistent."); return; }
        System.out.print("Categorie (FICTIUNE, NON_FICTIUNE, STIINTA, ISTORIE, FILOSOFIE, POEZIE, BIOGRAFIE, TEHNOLOGIE, ARTA, EDUCATIE): ");
        Categorie categorie = Categorie.valueOf(scanner.nextLine().toUpperCase());
        System.out.print("An publicare: ");
        int an = Integer.parseInt(scanner.nextLine());
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Numar exemplare: ");
        int nr = Integer.parseInt(scanner.nextLine());

        Carte carte;
        if (tip == 2) {
            System.out.print("Dimensiune (MB): ");
            double mb = Double.parseDouble(scanner.nextLine());
            System.out.print("Format (PDF/EPUB/MOBI): ");
            String format = scanner.nextLine();
            carte = new EBook(0, titlu, autor, categorie, an, isbn, nr, nr, mb, format);
        } else if (tip == 3) {
            System.out.print("Durata (minute): ");
            int durata = Integer.parseInt(scanner.nextLine());
            System.out.print("Narator: ");
            String narator = scanner.nextLine();
            carte = new AudioBook(0, titlu, autor, categorie, an, isbn, nr, nr, durata, narator);
        } else {
            carte = new Carte(0, titlu, autor, categorie, an, isbn, nr, nr);
        }
        service.adaugaCarte(carte);
        System.out.println("Carte adaugata cu ID: " + carte.getId());
    }

    private static void adaugaAutor() {
        System.out.print("Nume: ");
        String nume = scanner.nextLine();
        System.out.print("Nationalitate: ");
        String nat = scanner.nextLine();
        System.out.print("An nastere: ");
        int an = Integer.parseInt(scanner.nextLine());
        Autor autor = new Autor(0, nume, nat, an);
        service.adaugaAutor(autor);
        System.out.println("Autor adaugat cu ID: " + autor.getId());
    }

    private static void adaugaUtilizator() {
        System.out.print("Nume: ");
        String nume = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Telefon: ");
        String telefon = scanner.nextLine();
        System.out.print("Adresa: ");
        String adresa = scanner.nextLine();
        Utilizator u = new Utilizator(0, nume, email, telefon, adresa);
        service.adaugaUtilizator(u);
        System.out.println("Utilizator adaugat cu ID: " + u.getId());
    }

    private static void adaugaImprumut() {
        System.out.print("ID utilizator: ");
        int idUtilizator = Integer.parseInt(scanner.nextLine());
        Utilizator u = service.findUtilizatorById(idUtilizator);
        if (u == null) { System.out.println("Utilizator inexistent."); return; }
        System.out.print("ID carte: ");
        int idCarte = Integer.parseInt(scanner.nextLine());
        Carte c = service.findCarteById(idCarte);
        if (c == null) { System.out.println("Carte inexistenta."); return; }
        LocalDate azi = LocalDate.now();
        Imprumut imprumut = new Imprumut(0, u, c, azi, azi.plusDays(14), null, StatusImprumut.ACTIV);
        service.adaugaImprumut(imprumut);
        System.out.println("Imprumut adaugat cu ID: " + imprumut.getId());
    }

    private static void adaugaRecenzie() {
        System.out.print("ID utilizator: ");
        int idUtilizator = Integer.parseInt(scanner.nextLine());
        Utilizator u = service.findUtilizatorById(idUtilizator);
        if (u == null) { System.out.println("Utilizator inexistent."); return; }
        System.out.print("ID carte: ");
        int idCarte = Integer.parseInt(scanner.nextLine());
        Carte c = service.findCarteById(idCarte);
        if (c == null) { System.out.println("Carte inexistenta."); return; }
        System.out.print("Rating (1-5): ");
        int rating = Integer.parseInt(scanner.nextLine());
        System.out.print("Comentariu: ");
        String comentariu = scanner.nextLine();
        Recenzie r = new Recenzie(0, u, c, rating, comentariu, LocalDate.now());
        service.adaugaRecenzie(r);
        System.out.println("Recenzie adaugata cu ID: " + r.getId());
    }

    private static void adaugaRezervare() {
        System.out.print("ID utilizator: ");
        int idUtilizator = Integer.parseInt(scanner.nextLine());
        Utilizator u = service.findUtilizatorById(idUtilizator);
        if (u == null) { System.out.println("Utilizator inexistent."); return; }
        System.out.print("ID carte: ");
        int idCarte = Integer.parseInt(scanner.nextLine());
        Carte c = service.findCarteById(idCarte);
        if (c == null) { System.out.println("Carte inexistenta."); return; }
        LocalDate azi = LocalDate.now();
        Rezervare r = new Rezervare(0, u, c, azi, azi.plusDays(7), true);
        service.adaugaRezervare(r);
        System.out.println("Rezervare adaugata cu ID: " + r.getId());
    }

    private static void returneazaImprumut() {
        System.out.print("ID imprumut: ");
        int id = Integer.parseInt(scanner.nextLine());
        service.returneazaImprumut(id);
        System.out.println("Imprumut returnat.");
    }

    private static void cautaCartiDupaTitlu() {
        System.out.print("Titlu (partial): ");
        String q = scanner.nextLine();
        List<Carte> rez = service.cautaCartiDupaTitlu(q);
        rez.forEach(c -> System.out.println(c.afiseaza()));
    }

    private static void cautaCartiDupaAutor() {
        System.out.print("Nume autor (partial): ");
        String q = scanner.nextLine();
        List<Carte> rez = service.cautaCartiDupaAutor(q);
        rez.forEach(c -> System.out.println(c.afiseaza()));
    }

    private static void filtreazaCartiDupaCategorie() {
        System.out.print("Categorie: ");
        Categorie cat = Categorie.valueOf(scanner.nextLine().toUpperCase());
        List<Carte> rez = service.filtreazaCartiDupaCategorie(cat);
        rez.forEach(c -> System.out.println(c.afiseaza()));
    }

    private static void afiseazaCartiPeCategorii() {
        Map<Categorie, List<Carte>> grupate = service.grupeazaCartiPeCategorii();
        grupate.forEach((cat, carti) -> {
            System.out.println("\n--- " + cat + " ---");
            carti.forEach(c -> System.out.println("  " + c.afiseaza()));
        });
    }

    private static void afiseazaRaportCategorii() {
        Map<Categorie, Long> raport = service.raportCartiPeCategorii();
        raport.forEach((cat, count) -> System.out.println(cat + ": " + count + " carti"));
    }

    private static void afiseazaTopCarti() {
        System.out.print("Numar carti in top: ");
        int n = Integer.parseInt(scanner.nextLine());
        List<Carte> top = service.getTopCartiDupaRecenzii(n);
        top.forEach(c -> {
            double medie = service.getMedieRatingCarte(c.getId());
            System.out.println(c.afiseaza() + " - Rating mediu: " + String.format("%.1f", medie));
        });
    }

    private static void afiseazaImprumuturiActive() {
        List<Imprumut> active = service.getImprumuturiActive();
        active.forEach(i -> System.out.println(i.afiseaza()));
    }

    private static void afiseazaImprumuturiIntarziate() {
        List<Imprumut> intarziate = service.getImprumuturiIntarziate();
        intarziate.forEach(i -> System.out.println(i.afiseaza()));
    }

    private static void afiseazaMedieRating() {
        System.out.print("ID carte: ");
        int id = Integer.parseInt(scanner.nextLine());
        double medie = service.getMedieRatingCarte(id);
        System.out.println("Rating mediu: " + String.format("%.2f", medie));
    }

    private static void afiseazaToateCartile() {
        service.getAllCarti().forEach(c -> System.out.println(c.afiseaza()));
    }

    private static void afiseazaTotiAutorii() {
        service.getAllAutori().forEach(a -> System.out.println(a.afiseaza()));
    }

    private static void afiseazaTotiUtilizatorii() {
        service.getAllUtilizatori().forEach(u -> System.out.println(u.afiseaza()));
    }

    private static void stergeCarte() {
        System.out.print("ID carte: ");
        int id = Integer.parseInt(scanner.nextLine());
        service.stergeCarte(id);
        System.out.println("Carte stearsa.");
    }

    private static void stergeAutor() {
        System.out.print("ID autor: ");
        int id = Integer.parseInt(scanner.nextLine());
        service.stergeAutor(id);
        System.out.println("Autor sters.");
    }

    private static void stergeUtilizator() {
        System.out.print("ID utilizator: ");
        int id = Integer.parseInt(scanner.nextLine());
        service.stergeUtilizator(id);
        System.out.println("Utilizator sters.");
    }
}
