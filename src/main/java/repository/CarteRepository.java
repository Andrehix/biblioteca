package repository;

import model.*;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarteRepository {
    private final Connection connection;
    private final AutorRepository autorRepository;

    public CarteRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
        this.autorRepository = new AutorRepository();
    }

    public void adauga(Carte carte) {
        String sql = "INSERT INTO carti (titlu, autor_id, categorie, an_publicare, isbn, nr_exemplare, exemplare_disponibile, tip, dimensiune_mb, format, durata_minute, narator) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, carte.getTitlu());
            stmt.setInt(2, carte.getAutor() != null ? carte.getAutor().getId() : 0);
            stmt.setString(3, carte.getCategorie().name());
            stmt.setInt(4, carte.getAnPublicare());
            stmt.setString(5, carte.getIsbn());
            stmt.setInt(6, carte.getNrExemplare());
            stmt.setInt(7, carte.getExemplareDisponibile());

            if (carte instanceof EBook eb) {
                stmt.setString(8, "EBOOK");
                stmt.setDouble(9, eb.getDimensiuneMB());
                stmt.setString(10, eb.getFormat());
                stmt.setNull(11, Types.INTEGER);
                stmt.setNull(12, Types.VARCHAR);
            } else if (carte instanceof AudioBook ab) {
                stmt.setString(8, "AUDIOBOOK");
                stmt.setNull(9, Types.DOUBLE);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setInt(11, ab.getDurataMinute());
                stmt.setString(12, ab.getNarator());
            } else {
                stmt.setString(8, "FIZICA");
                stmt.setNull(9, Types.DOUBLE);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setNull(11, Types.INTEGER);
                stmt.setNull(12, Types.VARCHAR);
            }
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    carte.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la adaugarea cartii: " + e.getMessage());
        }
    }

    public List<Carte> findAll() {
        List<Carte> carti = new ArrayList<>();
        String sql = "SELECT * FROM carti";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                carti.add(mapCarte(rs));
            }
        } catch (SQLException e) {
            System.err.println("Eroare la citirea cartilor: " + e.getMessage());
        }
        return carti;
    }

    public Carte findById(int id) {
        String sql = "SELECT * FROM carti WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapCarte(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la cautarea cartii: " + e.getMessage());
        }
        return null;
    }

    public void update(Carte carte) {
        String sql = "UPDATE carti SET titlu = ?, autor_id = ?, categorie = ?, an_publicare = ?, isbn = ?, nr_exemplare = ?, exemplare_disponibile = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, carte.getTitlu());
            stmt.setInt(2, carte.getAutor() != null ? carte.getAutor().getId() : 0);
            stmt.setString(3, carte.getCategorie().name());
            stmt.setInt(4, carte.getAnPublicare());
            stmt.setString(5, carte.getIsbn());
            stmt.setInt(6, carte.getNrExemplare());
            stmt.setInt(7, carte.getExemplareDisponibile());
            stmt.setInt(8, carte.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la actualizarea cartii: " + e.getMessage());
        }
    }

    public void sterge(int id) {
        String sql = "DELETE FROM carti WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la stergerea cartii: " + e.getMessage());
        }
    }

    private Carte mapCarte(ResultSet rs) throws SQLException {
        String tip = rs.getString("tip");
        Autor autor = autorRepository.findById(rs.getInt("autor_id"));
        Categorie categorie = Categorie.valueOf(rs.getString("categorie"));

        Carte carte;
        if ("EBOOK".equals(tip)) {
            EBook eb = new EBook();
            eb.setDimensiuneMB(rs.getDouble("dimensiune_mb"));
            eb.setFormat(rs.getString("format"));
            carte = eb;
        } else if ("AUDIOBOOK".equals(tip)) {
            AudioBook ab = new AudioBook();
            ab.setDurataMinute(rs.getInt("durata_minute"));
            ab.setNarator(rs.getString("narator"));
            carte = ab;
        } else {
            carte = new Carte();
        }

        carte.setId(rs.getInt("id"));
        carte.setTitlu(rs.getString("titlu"));
        carte.setAutor(autor);
        carte.setCategorie(categorie);
        carte.setAnPublicare(rs.getInt("an_publicare"));
        carte.setIsbn(rs.getString("isbn"));
        carte.setNrExemplare(rs.getInt("nr_exemplare"));
        carte.setExemplareDisponibile(rs.getInt("exemplare_disponibile"));
        return carte;
    }
}
