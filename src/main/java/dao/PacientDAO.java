package dao;

import model.Pacient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PacientDAO {
    public void crearTaula() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS pacient (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nom TEXT NOT NULL,
                    sip TEXT NOT NULL UNIQUE,
                    edat INTEGER NOT NULL
                )
                """;
        try (Connection connexio = ConnexioBD.connectar();
             Statement statement = connexio.createStatement()) {
            statement.execute(sql);
        }
    }

    public boolean inserirSiNoExisteix(Pacient pacient) throws SQLException {
        String sql = "INSERT OR IGNORE INTO pacient (nom, sip, edat) VALUES (?, ?, ?)";
        try (Connection connexio = ConnexioBD.connectar();
             PreparedStatement ps = connexio.prepareStatement(sql)) {
            ps.setString(1, pacient.getNom());
            ps.setString(2, pacient.getSip());
            ps.setInt(3, pacient.getEdat());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Pacient> llistar() throws SQLException {
        List<Pacient> pacients = new ArrayList<>();
        String sql = "SELECT id, nom, sip, edat FROM pacient ORDER BY nom";
        try (Connection connexio = ConnexioBD.connectar();
             PreparedStatement ps = connexio.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                pacients.add(new Pacient(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("sip"),
                        rs.getInt("edat")
                ));
            }
        }
        return pacients;
    }
}
