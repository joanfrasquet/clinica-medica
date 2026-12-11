package dao;

import model.Especialista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EspecialistaDAO {
    public void crearTaula() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS especialista (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nom TEXT NOT NULL,
                    especialitat TEXT NOT NULL,
                    UNIQUE(nom, especialitat)
                )
                """;
        try (Connection connexio = ConnexioBD.connectar();
             Statement statement = connexio.createStatement()) {
            statement.execute(sql);
        }
    }

    public boolean inserirSiNoExisteix(Especialista especialista) throws SQLException {
        String sql = "INSERT OR IGNORE INTO especialista (nom, especialitat) VALUES (?, ?)";
        try (Connection connexio = ConnexioBD.connectar();
             PreparedStatement ps = connexio.prepareStatement(sql)) {
            ps.setString(1, especialista.getNom());
            ps.setString(2, especialista.getEspecialitat());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Especialista> llistar() throws SQLException {
        List<Especialista> especialistes = new ArrayList<>();
        String sql = "SELECT id, nom, especialitat FROM especialista ORDER BY nom, especialitat";
        try (Connection connexio = ConnexioBD.connectar();
             PreparedStatement ps = connexio.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                especialistes.add(new Especialista(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("especialitat")
                ));
            }
        }
        return especialistes;
    }
}
