package cuarteto.proyectoexamen.conection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    public static final String URL = "jdbc:mysql://localhost/embotelladora_los_andes";
    public static final String USER = "root";
    public static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        Connection conec = DriverManager.getConnection(URL, USER, PASS);
        System.out.println("La conexión a la base de datos:" + URL + "se ha realizado con éxito ");
        return conec;
    }
}

