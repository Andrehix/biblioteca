package repository;

import model.Utilizator;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilizatorRepository {
    private final Connection connection;

    public UtilizatorRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public void adauga(Utilizator utilizator) {
        String sql = "INSERT INTO utilizatori (nume, email, telefon, adresa) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, utilizator.getNume());
            stmt.setString(2, utilizator.getEmail());
            stmt.setString(3, utilizator.getTelefon());
            stmt.setString(4, utilizator.getAdresa());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    utilizator.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la adaugarea utilizatorului: " + e.getMessage());
        }
    }

    public List<Utilizator> findAll() {
        List<Utilizator> utilizatori = new ArrayList<>();
        String sql = "SELECT * FROM utilizatori";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                utilizatori.add(mapUtilizator(rs));
            }
        } catch (SQLException e) {
            System.err.println("Eroare la citirea utilizatorilor: " + e.getMessage());
        }
        return utilizatori;
    }

    public Utilizator findById(int id) {
        String sql = "SELECT * FROM utilizatori WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapUtilizator(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la cautarea utilizatorului: " + e.getMessage());
        }
        return null;
    }

    public void update(Utilizator utilizator) {
        String sql = "UPDATE utilizatori SET nume = ?, email = ?, telefon = ?, adresa = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, utilizator.getNume());
            stmt.setString(2, utilizator.getEmail());
            stmt.setString(3, utilizator.getTelefon());
            stmt.setString(4, utilizator.getAdresa());
            stmt.setInt(5, utilizator.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la actualizarea utilizatorului: " + e.getMessage());
        }
    }

    public void sterge(int id) {
        String sql = "DELETE FROM utilizatori WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la stergerea utilizatorului: " + e.getMessage());
        }
    }

    private Utilizator mapUtilizator(ResultSet rs) throws SQLException {
        Utilizator u = new Utilizator();
        u.setId(rs.getInt("id"));
        u.setNume(rs.getString("nume"));
        u.setEmail(rs.getString("email"));
        u.setTelefon(rs.getString("telefon"));
        u.setAdresa(rs.getString("adresa"));
        return u;
    }
}
