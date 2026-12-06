package cuarteto.proyectoexamen.repository;

<<<<<<< HEAD
import cuarteto.proyectoexamen.connection.ConexionBD;
=======
import cuarteto.proyectoexamen.conection.ConexionBD;
>>>>>>> bda46e9 (a)
import cuarteto.proyectoexamen.model.Cliente;
import cuarteto.proyectoexamen.model.Despacho;
import cuarteto.proyectoexamen.model.DetalleDespacho;
import cuarteto.proyectoexamen.model.EstadoDespacho;
import cuarteto.proyectoexamen.model.Producto;
<<<<<<< HEAD
import cuarteto.proyectoexamen.repository.ProductoRepository;
=======
>>>>>>> bda46e9 (a)

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DespachoRepository {

    private final ProductoRepository productoRepository = new ProductoRepository();

    public List<Despacho> obtenerTodos() {
        List<Despacho> despachos = new ArrayList<>();
        String sql = "SELECT d.numero_despacho, d.fecha, d.estado, " +
                     "c.rut, c.nombre, c.direccion, c.telefono " +
                     "FROM despachos d " +
                     "JOIN clientes c ON c.rut = d.rut_cliente " +
                     "ORDER BY d.fecha DESC";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("direccion"),
                        rs.getString("telefono"));

                String numero = rs.getString("numero_despacho");
                java.time.LocalDate fecha = rs.getDate("fecha").toLocalDate();
                EstadoDespacho estado = EstadoDespacho.valueOf(rs.getString("estado"));

                List<DetalleDespacho> detalles = cargarDetalles(con, numero);

                Despacho despacho = new Despacho(numero, fecha, cliente);
                despacho.reconstruir(estado, detalles);
                despachos.add(despacho);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener despachos: " + e.getMessage(), e);
        }
        return despachos;
    }

    public void registrar(Despacho despacho) {
        String sqlDespacho = "INSERT INTO despachos (numero_despacho, fecha, rut_cliente, estado) " +
                             "VALUES (?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO detalle_despacho " +
                            "(numero_despacho, codigo_producto, cantidad, precio_unitario) " +
                            "VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement psD = con.prepareStatement(sqlDespacho);
                 PreparedStatement psDet = con.prepareStatement(sqlDetalle)) {

                psD.setString(1, despacho.getNumeroDespacho());
                psD.setDate(2, Date.valueOf(despacho.getFecha()));
                psD.setString(3, despacho.getCliente().getRut());
                psD.setString(4, despacho.getEstado().name());
                psD.executeUpdate();

                for (DetalleDespacho det : despacho.getDetalles()) {
                    psDet.setString(1, despacho.getNumeroDespacho());
                    psDet.setString(2, det.getProducto().getCodigo());
                    psDet.setInt(3, det.getCantidad());
                    psDet.setDouble(4, det.getPrecioUnitario());
                    psDet.addBatch();
                }
                psDet.executeBatch();
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw new RuntimeException("Error al registrar despacho: " + e.getMessage(), e);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de conexión: " + e.getMessage(), e);
        }
    }

    public void actualizar(Despacho despacho) {
        String sql = "UPDATE despachos SET estado = ? WHERE numero_despacho = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, despacho.getEstado().name());
            ps.setString(2, despacho.getNumeroDespacho());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar despacho: " + e.getMessage(), e);
        }
    }

    private List<DetalleDespacho> cargarDetalles(Connection con, String numeroDespacho)
            throws SQLException {

        List<DetalleDespacho> detalles = new ArrayList<>();
        String sql = "SELECT codigo_producto, cantidad, precio_unitario " +
                     "FROM detalle_despacho WHERE numero_despacho = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, numeroDespacho);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Producto producto = productoRepository.buscarPorCodigo(
                            rs.getString("codigo_producto"));
                    DetalleDespacho detalle = new DetalleDespacho(
                            producto,
                            rs.getInt("cantidad"),
                            rs.getDouble("precio_unitario"));
                    detalles.add(detalle);
                }
            }
        }
        return detalles;
    }
}
