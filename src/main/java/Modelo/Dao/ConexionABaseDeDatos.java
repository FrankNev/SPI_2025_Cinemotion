package Modelo.Dao;
import java.sql.*;
import io.github.cdimascio.dotenv.Dotenv;

public class ConexionABaseDeDatos {

    private static final Dotenv dotenv = Dotenv.load();
    private static final String URL = "jdbc:mysql://" + dotenv.get("DB_HOST") + ":" + 
            dotenv.get("DB_PORT") + "/" + dotenv.get("DB_NAME");
    private static final String USER = dotenv.get("DB_USER");
    private static final String PASSWORD = dotenv.get("DB_PASSWORD");

    private ConexionABaseDeDatos() {}

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            throw e;
        }
    }
}
