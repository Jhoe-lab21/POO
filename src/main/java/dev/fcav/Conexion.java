package dev.fcav;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    // Asegúrate de que el puerto sea el correcto (XAMPP usa 3306)
    private static final String URL = "jdbc:mysql://localhost:3306/productos_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // En XAMPP normalmente está vacío

    public static Connection getConexion() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return con;
    }
}

/*CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DOUBLE NOT NULL,
    stock INT NOT NULL
); */