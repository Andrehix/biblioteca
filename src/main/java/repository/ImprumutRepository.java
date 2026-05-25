package repository;

import model.*;
import util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ImprumutRepository {
    private final Connection connection;
    private final UtilizatorRepository utilizatorRepository;
    private final CarteRepository carteRepository;

    public ImprumutRepository() {
        this.connection = DatabaseConnection.getInstance().getConnection();
        this.utilizatorRepository = new UtilizatorRepository();
        this.carteRepository = new CarteRepository();
    }

    public void adauga(Imprumut imprumut) {
        String sql = "INSERT INTO imprumuturi (utilizator_id, carte_id, data_imprumut, data_scadenta, data_returnare, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, imprumut.getUtilizator().getId());
            stmt.setInt(2, imprumut.getCarte().getId());
            stmt.setDate(3, Date.valueOf(imprumut.getDataImprumut()));
            stmt.setDate(4, Date.valueOf(imprumut.getDataScadenta()));
            stmt.setDate(5, imprumut.getDataReturnare() != null ? Date.valueOf(imprumut.getDataReturnare()) : null);
            stmt.setString(6, imprumut.getStatus().name());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    imprumut.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la adaugarea imprumutului: " + e.getMessage());
        }
    }

    public List<Imprumut> findAll() {
        List<Imprumut> imprumuturi = new ArrayList<>();
        String sql = "SELECT * FROM imprumuturi";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                imprumuturi.add(mapImprumut(rs));
            }
        } catch (SQLException e) {
            System.err.println("Eroare la citirea imprumuturilor: " + e.getMessage());
        }
        return imprumuturi;
    }

    public Imprumut findById(int id) {
        String sql = "SELECT * FROM imprumuturi WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapImprumut(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Eroare la cautarea imprumutului: " + e.getMessage());
        }
        return null;
    }

    public void update(Imprumut imprumut) {
        String sql = "UPDATE imprumuturi SET utilizator_id = ?, carte_id = ?, data_imprumut = ?, data_scadenta = ?, data_returnare = ?, status = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, imprumut.getUtilizator().getId());
            stmt.setInt(2, imprumut.getCarte().getId());
            stmt.setDate(3, Date.valueOf(imprumut.getDataImprumut()));
            stmt.setDate(4, Date.valueOf(imprumut.getDataScadenta()));
            stmt.setDate(5, imprumut.getDataReturnare() != null ? Date.valueOf(imprumut.getDataReturnare()) : null);
            stmt.setString(6, imprumut.getStatus().name());
            stmt.setInt(7, imprumut.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la actualizarea imprumutului: " + e.getMessage());
        }
    }

    public void sterge(int id) {
        String sql = "DELETE FROM imprumuturi WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Eroare la stergerea imprumutului: " + e.getMessage());
        }
    }

    private Imprumut mapImprumut(ResultSet rs) throws SQLException {
        Imprumut i = new Imprumut();
        i.setId(rs.getInt("id"));
        i.setUtilizator(utilizatorRepository.findById(rs.getInt("utilizator_id")));
        i.setCarte(carteRepository.findById(rs.getInt("carte_id")));
        i.setDataImprumut(rs.getDate("data_imprumut").toLocalDate());
        i.setDataScadenta(rs.getDate("data_scadenta").toLocalDate());
        Date dr = rs.getDate("data_returnare");
        i.setDataReturnare(dr != null ? dr.toLocalDate() : null);
        i.setStatus(StatusImprumut.valueOf(rs.getString("status")));
        return i;
    }
}
