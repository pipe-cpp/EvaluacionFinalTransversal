package cuarteto.proyectoexamen.repository;

import cuarteto.proyectoexamen.conection.ConexionBD;
import cuarteto.proyectoexamen.exception.ProductoDuplicadoException;
import cuarteto.proyectoexamen.exception.ProductoNoEncontradoException;
import cuarteto.proyectoexamen.exception.StockInsuficienteException;
import cuarteto.proyectoexamen.model.AguaEmbotellada;
import cuarteto.proyectoexamen.model.BebidaCarbonatada;
import cuarteto.proyectoexamen.model.BebidaNatural;
import cuarteto.proyectoexamen.model.GestionInventario;
import cuarteto.proyectoexamen.model.Gestionable;
import cuarteto.proyectoexamen.model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepository implements GestionInventario, Gestionable {

    private static final String TIPO_CARBONATADA = "CARBONATADA";
    private static final String TIPO_NATURAL = "NATURAL";
    private static final String TIPO_AGUA = "AGUA";

    // ================================================================
    // LISTAR / BUSCAR
    // ================================================================

    public ArrayList<Producto> obtenerTodos() {
        String sql = "SELECT * FROM productos ORDER BY codigo";
        ArrayList<Producto> productos = new ArrayList<>();

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                productos.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los productos: " + e.getMessage(), e);
        }
        return productos;
    }

    public Producto buscarPorCodigo(String codigo) throws ProductoNoEncontradoException {
        String sql = "SELECT * FROM productos WHERE codigo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
                throw new ProductoNoEncontradoException(
                        "No existe un producto con el código " + codigo);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar producto: " + e.getMessage(), e);
        }
    }

    // ================================================================
    // CRUD (Gestionable)
    // ================================================================

    @Override
    public void registrar(Producto producto) throws ProductoDuplicadoException {
        String sql = "INSERT INTO productos "
                + "(codigo, nombre, precio_unitario, stock, volumen_ml, tipo, "
                + "nivel_gasificacion, sabor, porcentaje_fruta, contiene_conservantes, tipo_agua, origen) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getCodigo());
            ps.setString(2, producto.getNombre());
            ps.setDouble(3, producto.getPrecioUnitario());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getVolumenMl());

            if (producto instanceof BebidaCarbonatada bc) {
                ps.setString(6, TIPO_CARBONATADA);
                ps.setDouble(7, bc.getNivelGasificacion());
                ps.setString(8, bc.getSabor());
                ps.setNull(9, Types.DECIMAL);
                ps.setNull(10, Types.BOOLEAN);
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
            } else if (producto instanceof BebidaNatural bn) {
                ps.setString(6, TIPO_NATURAL);
                ps.setNull(7, Types.DECIMAL);
                ps.setNull(8, Types.VARCHAR);
                ps.setDouble(9, bn.getPorcentajeFruta());
                ps.setBoolean(10, bn.isContieneConservantes());
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
            } else if (producto instanceof AguaEmbotellada ae) {
                ps.setString(6, TIPO_AGUA);
                ps.setNull(7, Types.DECIMAL);
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.DECIMAL);
                ps.setNull(10, Types.BOOLEAN);
                ps.setString(11, ae.getTipoAgua());
                ps.setString(12, ae.getOrigen());
            } else {
                throw new IllegalArgumentException("Tipo de producto desconocido.");
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                throw new ProductoDuplicadoException(
                        "Ya existe un producto con el código " + producto.getCodigo());
            }
            throw new RuntimeException("No se pudo registrar el producto: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Producto producto) throws ProductoNoEncontradoException {
        String sql = "UPDATE productos SET nombre = ?, precio_unitario = ?, stock = ?, "
                + "volumen_ml = ?, tipo = ?, nivel_gasificacion = ?, sabor = ?, "
                + "porcentaje_fruta = ?, contiene_conservantes = ?, tipo_agua = ?, origen = ? "
                + "WHERE codigo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecioUnitario());
            ps.setInt(3, producto.getStock());
            ps.setInt(4, producto.getVolumenMl());

            if (producto instanceof BebidaCarbonatada bc) {
                ps.setString(5, TIPO_CARBONATADA);
                ps.setDouble(6, bc.getNivelGasificacion());
                ps.setString(7, bc.getSabor());
                ps.setNull(8, Types.DECIMAL);
                ps.setNull(9, Types.BOOLEAN);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.VARCHAR);
            } else if (producto instanceof BebidaNatural bn) {
                ps.setString(5, TIPO_NATURAL);
                ps.setNull(6, Types.DECIMAL);
                ps.setNull(7, Types.VARCHAR);
                ps.setDouble(8, bn.getPorcentajeFruta());
                ps.setBoolean(9, bn.isContieneConservantes());
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.VARCHAR);
            } else if (producto instanceof AguaEmbotellada ae) {
                ps.setString(5, TIPO_AGUA);
                ps.setNull(6, Types.DECIMAL);
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.DECIMAL);
                ps.setNull(9, Types.BOOLEAN);
                ps.setString(10, ae.getTipoAgua());
                ps.setString(11, ae.getOrigen());
            } else {
                throw new IllegalArgumentException("Tipo de producto desconocido.");
            }

            ps.setString(12, producto.getCodigo());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new ProductoNoEncontradoException(
                        "No existe un producto con el código " + producto.getCodigo());
            }

        } catch (SQLException e) {
            throw new RuntimeException("No se pudo actualizar el producto: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String codigo) throws ProductoNoEncontradoException {
        String sql = "DELETE FROM productos WHERE codigo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new ProductoNoEncontradoException(
                        "No existe un producto con el código " + codigo);
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                throw new RuntimeException(
                        "No se puede eliminar el producto: está asociado a un despacho.");
            }
            throw new RuntimeException("No se pudo eliminar el producto: " + e.getMessage(), e);
        }
    }

    // ================================================================
    // INVENTARIO (GestionInventario)
    // ================================================================

    @Override
    public List<Producto> listarProductos() {
        return obtenerTodos();
    }

    @Override
    public void agregarStock(String codigo, int cantidad) throws ProductoNoEncontradoException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a agregar debe ser mayor que 0.");
        }

        String sql = "UPDATE productos SET stock = stock + ? WHERE codigo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cantidad);
            ps.setString(2, codigo);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new ProductoNoEncontradoException(
                        "No existe un producto con el código " + codigo);
            }

        } catch (SQLException e) {
            throw new RuntimeException("No se pudo agregar stock: " + e.getMessage(), e);
        }
    }

    @Override
    public void descontarStock(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a descontar debe ser mayor que 0.");
        }

        String sql = "UPDATE productos SET stock = stock - ? WHERE codigo = ? AND stock >= ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cantidad);
            ps.setString(2, codigo);
            ps.setInt(3, cantidad);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                // No se actualizó: o no existe el producto, o no hay stock suficiente.
                String consulta = "SELECT stock FROM productos WHERE codigo = ?";
                try (PreparedStatement psConsulta = con.prepareStatement(consulta)) {
                    psConsulta.setString(1, codigo);
                    try (ResultSet rs = psConsulta.executeQuery()) {
                        if (!rs.next()) {
                            throw new ProductoNoEncontradoException(
                                    "No existe un producto con el código " + codigo);
                        }
                        int stockActual = rs.getInt("stock");
                        throw new StockInsuficienteException(
                                "Stock insuficiente para el producto " + codigo
                                        + ". Disponible: " + stockActual
                                        + ", solicitado: " + cantidad);
                    }
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("No se pudo descontar stock: " + e.getMessage(), e);
        }
    }

    @Override
    public int consultarStock(String codigo) throws ProductoNoEncontradoException {
        return buscarPorCodigo(codigo).getStock();
    }

    // ================================================================
    // MAPEO ResultSet → Producto
    // ================================================================

    private static Producto mapear(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo");
        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        double precio = rs.getDouble("precio_unitario");
        int stock = rs.getInt("stock");
        int volumen = rs.getInt("volumen_ml");

        switch (tipo) {
            case TIPO_CARBONATADA:
                return new BebidaCarbonatada(codigo, nombre, precio, stock, volumen,
                        rs.getDouble("nivel_gasificacion"), rs.getString("sabor"));
            case TIPO_NATURAL:
                return new BebidaNatural(codigo, nombre, precio, stock, volumen,
                        rs.getDouble("porcentaje_fruta"), rs.getBoolean("contiene_conservantes"));
            case TIPO_AGUA:
                return new AguaEmbotellada(codigo, nombre, precio, stock, volumen,
                        rs.getString("tipo_agua"), rs.getString("origen"));
            default:
                throw new SQLException("Tipo de producto desconocido en la BD: " + tipo);
        }
    }
}

