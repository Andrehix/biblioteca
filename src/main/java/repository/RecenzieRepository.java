package repository;

import model.*;
import util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RecenzieRepository {
    private final Connection connection;
    private final UtilizatorRepository utilizatorRepository;
    private final CarteRepository carteRepository;

    public RecenzieRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
        this.utilizatorRepository = new UtilizatorRepository();
        this.carteRepository = new CarteRepository();
    }

    public void adauga(Recenzie recenzie) {
        String sql = "INSERT INTO recenzii (utilizator_id, carte_id, rating, comentariu, data) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, recenzie.getUtilizator().getId());
            stmt.setInt(2, recenzie.getCarte().getId());
            stmt.setInt(3, recenzie.getRating());
            stmt.setString(4, recenzie.getComentariu());
            stmt.setDate(5, Date.valueOf(recenzie.getData()));
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    recenzie.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la adaugarea recenziei: " + e.getMessage());
        }
    }

    public List<Recenzie> findAll() {
        List<Recenzie> recenzii = new ArrayList<>();
        String sql = "SELECT * FROM recenzii";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                recenzii.add(mapRecenzie(rs));
            }
        } catch (SQLException e) {
            System.err.println("Eroare la citirea recenziilor: " + e.getMessage());
        }
        return recenzii;
    }

    public void sterge(int id) {
        String sql = "DELETE FROM recenzii WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la stergerea recenziei: " + e.getMessage());
        }
    }

    private Recenzie mapRecenzie(ResultSet rs) throws SQLException {
        Recenzie r = new Recenzie();
        r.setId(rs.getInt("id"));
        r.setUtilizator(utilizatorRepository.findById(rs.getInt("utilizator_id")));
        r.setCarte(carteRepository.findById(rs.getInt("carte_id")));
        r.setRating(rs.getInt("rating"));
        r.setComentariu(rs.getString("comentariu"));
        r.setData(rs.getDate("data").toLocalDate());
        return r;
    }
}
