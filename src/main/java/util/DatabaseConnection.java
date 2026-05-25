package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:h2:file:./data/biblioteca;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static DatabaseConnection instance;
    private Connection connection;

    private DatabaseConnection() {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            createTables();
        } catch (SQLException e) {
            System.err.println("Eroare la conectarea la baza de date: " + e.getMessage());
        }
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    private void createTables() {
        String sql = """
            CREATE TABLE IF NOT EXISTS autori (
                id INT AUTO_INCREMENT PRIMARY KEY,
                nume VARCHAR(100) NOT NULL,
                nationalitate VARCHAR(50),
                an_nastere INT
            );

            CREATE TABLE IF NOT EXISTS utilizatori (
                id INT AUTO_INCREMENT PRIMARY KEY,
                nume VARCHAR(100) NOT NULL,
                email VARCHAR(100) UNIQUE,
                telefon VARCHAR(20),
                adresa VARCHAR(200)
            );

            CREATE TABLE IF NOT EXISTS carti (
                id INT AUTO_INCREMENT PRIMARY KEY,
                titlu VARCHAR(200) NOT NULL,
                autor_id INT,
                categorie VARCHAR(30),
                an_publicare INT,
                isbn VARCHAR(20),
                nr_exemplare INT DEFAULT 1,
                exemplare_disponibile INT DEFAULT 1,
                tip VARCHAR(20) DEFAULT 'FIZICA',
                dimensiune_mb DOUBLE,
                format VARCHAR(10),
                durata_minute INT,
                narator VARCHAR(100),
                FOREIGN KEY (autor_id) REFERENCES autori(id)
            );

            CREATE TABLE IF NOT EXISTS imprumuturi (
                id INT AUTO_INCREMENT PRIMARY KEY,
                utilizator_id INT,
                carte_id INT,
                data_imprumut DATE,
                data_scadenta DATE,
                data_returnare DATE,
                status VARCHAR(20),
                FOREIGN KEY (utilizator_id) REFERENCES utilizatori(id),
                FOREIGN KEY (carte_id) REFERENCES carti(id)
            );

            CREATE TABLE IF NOT EXISTS recenzii (
                id INT AUTO_INCREMENT PRIMARY KEY,
                utilizator_id INT,
                carte_id INT,
                rating INT CHECK (rating >= 1 AND rating <= 5),
                comentariu VARCHAR(500),
                data DATE,
                FOREIGN KEY (utilizator_id) REFERENCES utilizatori(id),
                FOREIGN KEY (carte_id) REFERENCES carti(id)
            );

            CREATE TABLE IF NOT EXISTS rezervari (
                id INT AUTO_INCREMENT PRIMARY KEY,
                utilizator_id INT,
                carte_id INT,
                data_rezervare DATE,
                data_expirare DATE,
                activa BOOLEAN DEFAULT TRUE,
                FOREIGN KEY (utilizator_id) REFERENCES utilizatori(id),
                FOREIGN KEY (carte_id) REFERENCES carti(id)
            );
            """;

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Eroare la crearea tabelelor: " + e.getMessage());
        }
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Eroare la inchiderea conexiunii: " + e.getMessage());
        }
    }
}
