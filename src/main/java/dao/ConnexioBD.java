package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexioBD {
    private static final String URL = "jdbc:sqlite:clinica.db";

    public static Connection connectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
