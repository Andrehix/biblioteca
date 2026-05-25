package service;

import model.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BibliotecaServiceTest {
    private static BibliotecaService service;
    private static int idAutorTest;
    private static int idUtilizatorTest;
    private static int idCarteTest;

    @BeforeAll
    static void setup() {
        service = new BibliotecaService();
        stergeToateDatele();
    }

    private static void stergeToateDatele() {
        for (var r : service.getAllRecenzii()) {
            try { service.stergeRecenzie(r.getId()); } catch (Exception ignored) {}
        }
        for (var r : service.getAllRezervari()) {
            try { service.stergeRezervare(r.getId()); } catch (Exception ignored) {}
        }
        for (var i : service.getAllImprumuturi()) {
            try { service.stergeImprumut(i.getId()); } catch (Exception ignored) {}
        }
        for (var c : service.getAllCarti()) {
            try { service.stergeCarte(c.getId()); } catch (Exception ignored) {}
        }
        for (var u : service.getAllUtilizatori()) {
            try { service.stergeUtilizator(u.getId()); } catch (Exception ignored) {}
        }
        for (var a : service.getAllAutori()) {
            try { service.stergeAutor(a.getId()); } catch (Exception ignored) {}
        }
    }

    @Test
    @Order(1)
    void testAdaugaAutor() {
        Autor autor = new Autor(0, "AutorTest JUnit", "Romana", 1980);
        service.adaugaAutor(autor);
        assertTrue(autor.getId() > 0);
        idAutorTest = autor.getId();
    }

    @Test
    @Order(2)
    void testAdaugaUtilizator() {
        Utilizator u = new Utilizator(0, "UserTest JUnit", "test@junit.com", "0700000000", "Adresa Test");
        service.adaugaUtilizator(u);
        assertTrue(u.getId() > 0);
        idUtilizatorTest = u.getId();
    }

    @Test
    @Order(3)
    void testAdaugaCarte() {
        Autor autor = service.findAutorById(idAutorTest);
        assertNotNull(autor);
        Carte carte = new Carte(0, "CarteTest JUnit", autor, Categorie.FICTIUNE, 2020, "ISBN-TEST-001", 5, 5);
        service.adaugaCarte(carte);
        assertTrue(carte.getId() > 0);
        idCarteTest = carte.getId();
    }

    @Test
    @Order(4)
    void testAdaugaImprumut() {
        Utilizator u = service.findUtilizatorById(idUtilizatorTest);
        Carte c = service.findCarteById(idCarteTest);
        assertNotNull(u);
        assertNotNull(c);
        int disponibileInainte = c.getExemplareDisponibile();
        LocalDate azi = LocalDate.now();
        Imprumut i = new Imprumut(0, u, c, azi, azi.plusDays(14), null, StatusImprumut.ACTIV);
        service.adaugaImprumut(i);
        assertTrue(i.getId() > 0);
        Carte dupa = service.findCarteById(idCarteTest);
        assertEquals(disponibileInainte - 1, dupa.getExemplareDisponibile());
    }

    @Test
    @Order(5)
    void testAdaugaRecenzie() {
        Utilizator u = service.findUtilizatorById(idUtilizatorTest);
        Carte c = service.findCarteById(idCarteTest);
        assertNotNull(u);
        assertNotNull(c);
        Recenzie r = new Recenzie(0, u, c, 5, "Foarte buna!", LocalDate.now());
        service.adaugaRecenzie(r);
        assertTrue(r.getId() > 0);
    }

    @Test
    @Order(6)
    void testReturneazaImprumut() {
        Utilizator u = service.findUtilizatorById(idUtilizatorTest);
        Carte c = service.findCarteById(idCarteTest);
        LocalDate azi = LocalDate.now();
        Imprumut i = new Imprumut(0, u, c, azi, azi.plusDays(14), null, StatusImprumut.ACTIV);
        service.adaugaImprumut(i);
        int disponibileInainte = service.findCarteById(idCarteTest).getExemplareDisponibile();
        service.returneazaImprumut(i.getId());
        Imprumut dupa = service.getAllImprumuturi().stream()
                .filter(imp -> imp.getId() == i.getId())
                .findFirst().orElse(null);
        assertNotNull(dupa);
        assertEquals(StatusImprumut.RETURNAT, dupa.getStatus());
        Carte carteDupa = service.findCarteById(idCarteTest);
        assertEquals(disponibileInainte + 1, carteDupa.getExemplareDisponibile());
    }

    @Test
    @Order(7)
    void testCautaCartiDupaTitlu() {
        var rez = service.cautaCartiDupaTitlu("CarteTest");
        assertFalse(rez.isEmpty());
    }

    @Test
    @Order(8)
    void testGetMedieRating() {
        double medie = service.getMedieRatingCarte(idCarteTest);
        assertTrue(medie >= 0.0);
    }

    @Test
    @Order(9)
    void testValidareAdaugaCarteTitluGol() {
        Carte c = new Carte(0, "", null, Categorie.FICTIUNE, 2020, "X", 1, 1);
        assertThrows(IllegalArgumentException.class, () -> service.adaugaCarte(c));
    }

    @Test
    @Order(10)
    void testValidareAdaugaUtilizatorEmailInvalid() {
        Utilizator u = new Utilizator(0, "X", "emailinvalid", "07", "A");
        assertThrows(IllegalArgumentException.class, () -> service.adaugaUtilizator(u));
    }
}
