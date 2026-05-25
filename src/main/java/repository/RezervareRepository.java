package repository;

import model.*;
import util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RezervareRepository {
    private final Connection connection;
    private final UtilizatorRepository utilizatorRepository;
    private final CarteRepository carteRepository;

    public RezervareRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
        this.utilizatorRepository = new UtilizatorRepository();
        this.carteRepository = new CarteRepository();
    }

    public void adauga(Rezervare rezervare) {
        String sql = "INSERT INTO rezervari (utilizator_id, carte_id, data_rezervare, data_expirare, activa) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, rezervare.getUtilizator().getId());
            stmt.setInt(2, rezervare.getCarte().getId());
            stmt.setDate(3, Date.valueOf(rezervare.getDataRezervare()));
            stmt.setDate(4, Date.valueOf(rezervare.getDataExpirare()));
            stmt.setBoolean(5, rezervare.isActiva());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    rezervare.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la adaugarea rezervarii: " + e.getMessage());
        }
    }

    public List<Rezervare> findAll() {
        List<Rezervare> rezervari = new ArrayList<>();
        String sql = "SELECT * FROM rezervari";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rezervari.add(mapRezervare(rs));
            }
        } catch (SQLException e) {
            System.err.println("Eroare la citirea rezervarilor: " + e.getMessage());
        }
        return rezervari;
    }

    public void sterge(int id) {
        String sql = "DELETE FROM rezervari WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la stergerea rezervarii: " + e.getMessage());
        }
    }

    private Rezervare mapRezervare(ResultSet rs) throws SQLException {
        Rezervare r = new Rezervare();
        r.setId(rs.getInt("id"));
        r.setUtilizator(utilizatorRepository.findById(rs.getInt("utilizator_id")));
        r.setCarte(carteRepository.findById(rs.getInt("carte_id")));
        r.setDataRezervare(rs.getDate("data_rezervare").toLocalDate());
        r.setDataExpirare(rs.getDate("data_expirare").toLocalDate());
        r.setActiva(rs.getBoolean("activa"));
        return r;
    }
}
