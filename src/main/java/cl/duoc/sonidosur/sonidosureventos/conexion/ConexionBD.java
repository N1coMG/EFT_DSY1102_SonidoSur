package cl.duoc.sonidosur.sonidosureventos.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/sonidosur_eventos";
    private static final String USER = "root";
    private static final String CLAVE = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, CLAVE);
    }
}
