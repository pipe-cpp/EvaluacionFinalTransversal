package cuarteto.proyectoexamen.repository;

<<<<<<< HEAD
import cuarteto.proyectoexamen.connection.ConexionBD;
=======
import cuarteto.proyectoexamen.conection.ConexionBD;
>>>>>>> bda46e9 (a)
import cuarteto.proyectoexamen.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {

    public List<Cliente> obtenerTodos() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT rut, nombre, direccion, telefono FROM clientes";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("direccion"),
                        rs.getString("telefono"));
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener clientes: " + e.getMessage(), e);
        }
        return clientes;
    }
}