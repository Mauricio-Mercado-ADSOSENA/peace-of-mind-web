package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 * Clase encargada de gestionar
 * la conexion con la base de datos MySQL.
 */
public class Conexion {

    private static final String URL =
        "jdbc:mysql://localhost:3306/peace_of_mind";

    private static final String USER =
        "root";

    private static final String PASSWORD =
        "";
    /**
 * Metodo encargado de conectar
 * la aplicacion con MySQL.
 */
    public static Connection conectar() {

        Connection conexion = null;

        try {

            Class.forName(
                "com.mysql.cj.jdbc.Driver"
            );

            conexion =
                DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
                );

            System.out.println(
                "Conexion exitosa"
            );

        } catch (Exception e) {

            System.out.println(
                "Error: " + e
            );
        }

        return conexion;
    }
}