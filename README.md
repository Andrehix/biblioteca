# Biblioteca Digitala

Proiect pentru Programare Avansata pe Obiecte - 2026

## Tema 4: Biblioteca Digitala

Sistem de gestiune a unei biblioteci digitale cu carti, autori, utilizatori, imprumuturi, recenzii si rezervari.

## Structura Proiectului

```
src/
├── main/java/
│   ├── model/          # Entitati (Carte, Autor, Utilizator, Imprumut, Recenzie, Rezervare)
│   ├── repository/     # DAO - acces la baza de date (JDBC)
│   ├── service/        # Logica de business
│   ├── audit/          # Serviciu de audit (CSV)
│   ├── util/           # Conexiune BD
│   └── ui/             # Meniu consola (Main)
└── test/java/
    └── service/        # Teste unitare JUnit
```

## Entitati (10+ clase)

1. `Carte` - clasa de baza pentru carti
2. `EBook` - mosteneste Carte (cu dimensiune si format)
3. `AudioBook` - mosteneste Carte (cu durata si narator)
4. `Autor` - informatii despre autori
5. `Utilizator` - utilizatorii bibliotecii
6. `Imprumut` - inregistrari de imprumut
7. `Recenzie` - recenzii ale cartilor
8. `Rezervare` - rezervari de carti
9. `Categorie` - enum cu 10 categorii
10. `StatusImprumut` - enum (ACTIV, RETURNAT, INTARZIAT)
11. `Afisabil` - interfata implementata de toate entitatile

## Actiuni disponibile (22 actiuni)

1. Adauga carte (fizica / eBook / audiobook)
2. Adauga autor
3. Adauga utilizator
4. Adauga imprumut
5. Adauga recenzie
6. Adauga rezervare
7. Returneaza imprumut
8. Cauta carti dupa titlu
9. Cauta carti dupa autor
10. Filtreaza carti dupa categorie
11. Afiseaza carti grupate pe categorii
12. Raport numar carti pe categorii
13. Top carti dupa recenzii
14. Afiseaza imprumuturi active
15. Afiseaza imprumuturi intarziate
16. Afiseaza media rating pentru o carte
17. Afiseaza toate cartile
18. Afiseaza toti autorii
19. Afiseaza toti utilizatorii
20. Sterge carte
21. Sterge autor
22. Sterge utilizator

## Schema Baza de Date (H2)

```sql
autori (id PK, nume, nationalitate, an_nastere)
utilizatori (id PK, nume, email, telefon, adresa)
carti (id PK, titlu, autor_id FK, categorie, an_publicare, isbn, nr_exemplare, exemplare_disponibile, tip, dimensiune_mb, format, durata_minute, narator)
imprumuturi (id PK, utilizator_id FK, carte_id FK, data_imprumut, data_scadenta, data_returnare, status)
recenzii (id PK, utilizator_id FK, carte_id FK, rating, comentariu, data)
rezervari (id PK, utilizator_id FK, carte_id FK, data_rezervare, data_expirare, activa)
```


## Rulare

### Cerinte
- Java 17+
- Maven 3.8+

### Build si rulare
```bash
# Compilare
mvn clean compile

# Rulare
mvn exec:java

# Rulare teste
mvn test
```

### Exemplu de utilizare
```
1. Adauga autor: "Mihai Eminescu", "Romana", 1850
2. Adauga carte: "Luceafarul", ID autor 1, POEZIE, 1883, ISBN-001, 3 exemplare
3. Adauga utilizator: "Ion Popescu", "ion@email.com"
4. Adauga imprumut: utilizator 1, carte 1
5. Adauga recenzie: utilizator 1, carte 1, rating 5
6. Returneaza imprumut: ID imprumut 1
```
