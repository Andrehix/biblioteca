package repository;

import model.Autor;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorRepository {
    private final Connection connection;

    public AutorRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public void adauga(Autor autor) {
        String sql = "INSERT INTO autori (nume, nationalitate, an_nastere) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, autor.getNume());
            stmt.setString(2, autor.getNationalitate());
            stmt.setInt(3, autor.getAnNastere());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    autor.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la adaugarea autorului: " + e.getMessage());
        }
    }

    public List<Autor> findAll() {
        List<Autor> autori = new ArrayList<>();
        String sql = "SELECT * FROM autori";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                autori.add(mapAutor(rs));
            }
        } catch (SQLException e) {
            System.err.println("Eroare la citirea autorilor: " + e.getMessage());
        }
        return autori;
    }

    public Autor findById(int id) {
        String sql = "SELECT * FROM autori WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapAutor(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la cautarea autorului: " + e.getMessage());
        }
        return null;
    }

    public void update(Autor autor) {
        String sql = "UPDATE autori SET nume = ?, nationalitate = ?, an_nastere = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, autor.getNume());
            stmt.setString(2, autor.getNationalitate());
            stmt.setInt(3, autor.getAnNastere());
            stmt.setInt(4, autor.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la actualizarea autorului: " + e.getMessage());
        }
    }

    public void sterge(int id) {
        String sql = "DELETE FROM autori WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la stergerea autorului: " + e.getMessage());
        }
    }

    private Autor mapAutor(ResultSet rs) throws SQLException {
        Autor a = new Autor();
        a.setId(rs.getInt("id"));
        a.setNume(rs.getString("nume"));
        a.setNationalitate(rs.getString("nationalitate"));
        a.setAnNastere(rs.getInt("an_nastere"));
        return a;
    }
}
