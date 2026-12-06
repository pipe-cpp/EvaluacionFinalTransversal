package cuarteto.proyectoexamen.repository;
import cuarteto.proyectoexamen.conection.ConexionBD;
import cuarteto.proyectoexamen.exception.ProductoDuplicadoException;
import cuarteto.proyectoexamen.exception.ProductoNoEncontradoException;
import cuarteto.proyectoexamen.exception.StockInsuficienteException;
import cuarteto.proyectoexamen.model.BebidaCarbonatada;
import cuarteto.proyectoexamen.model.BebidaNatural;
import cuarteto.proyectoexamen.model.AguaEmbotellada;
import cuarteto.proyectoexamen.model.Producto;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepository implements GestionInventario,Gestionable<Producto>{
    static final String TIPO_CARBONATADA = "CARBONATADA";
    static final String TIPO_NATURAL = "NATURAL";
    static final String TIPO_AGUA = "AGUA";

    public ArrayList<Producto> obtenerTodos() {

        String sql = "SELECT * FROM producto ORDER BY codigo";
        ArrayList<Producto> productos = new ArrayList<>();

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                productos.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new ProductoNoEncontradoException("Error al listar los productos.", e);
        }
        return productos;
    }

    static Producto mapear(ResultSet rs) throws SQLException {

        String tipo = rs.getString("tipo");
        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        double precio = rs.getDouble("precio_unitario");
        int stock = rs.getInt("stock");
        int volumen = rs.getInt("volumen_ml");
    }

//        switch (tipo) {
//            case TIPO_CARBONATADA:
//                return new BebidaCarbonatada(codigo, nombre, precio, stock, volumen,
//                        rs.getDouble("nivel_gasificacion"), rs.getString("sabor"));
//            case TIPO_NATURAL:
//                return new BebidaNatural(codigo, nombre, precio, stock, volumen,
//                        rs.getDouble("porcentaje_fruta"), rs.getBoolean("contiene_conservantes"));
//            case TIPO_AGUA:
//                return new AguaEmbotellada(codigo, nombre, precio, stock, volumen,
//                        rs.getString("tipo_agua"), rs.getString("origen"));
//            default:
//                throw new ExcepcionPersistencia("Tipo de producto desconocido en la BD: " + tipo);
//                }

    public void registrar(Producto producto) throws ProductoDuplicadoException {

        String sql = "INSERT INTO producto(codigo,nombre,precio_unitario,stock,volumen_ml,tipo,nivel_gasificacion,sabor,porcentaje_fruta,contiene_conservantes,tipo_agua,origen)" +
                "VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";

        try(Connection conexion = ConexionBD.getConnection();
            PreparedStatement ps = conexion.prepareStatement(sql))
        {

            ps.setString(1,producto.getCodigo());
            ps.setString(2,producto.getNombre());
            ps.setDouble(3,producto.getPrecioUnitario());
            ps.setInt(4,producto.getStock());
            ps.setInt(5,producto.getVolumenMl());

            if (producto instanceof BebidaCarbonatada)
            {
                BebidaCarbonatada carbonatada = (BebidaCarbonatada) producto;

                ps.setString(6,"CARBONATADA");
                ps.setDouble(7,carbonatada.getNivelGasificacion());
                ps.setString(8,carbonatada.getSabor());
                ps.setNull(9,Types.DECIMAL);
                ps.setNull(10,Types.BOOLEAN);
                ps.setNull(11,Types.VARCHAR);
                ps.setNull(12,Types.VARCHAR);

            } else if (producto instanceof BebidaNatural) {

                BebidaNatural natural = (BebidaNatural) producto;

                ps.setString(6,"NATURAL");
                ps.setNull(7,Types.DECIMAL);
                ps.setNull(8,Types.VARCHAR);
                ps.setDouble(9,natural.getPorcentajeFruta());
                ps.setBoolean(10,natural.isContieneConservantes());
                ps.setNull(11,Types.VARCHAR);
                ps.setNull(12,Types.VARCHAR);

            } else if (producto instanceof AguaEmbotellada) {

                AguaEmbotellada agua = (AguaEmbotellada) producto;

                ps.setString(6,"AGUA");
                ps.setNull(7,Types.DECIMAL);
                ps.setNull(8,Types.VARCHAR);
                ps.setNull(9,Types.DECIMAL);
                ps.setNull(10,Types.BOOLEAN);
                ps.setString(11,agua.getTipoAgua());
                ps.setString(12,agua.getOrigen());

            } else {
                throw new SQLException("Tipo de producto desconocido.");
            }

            ps.executeUpdate();

        } catch(SQLException e)
        {
            throw new ProductoNoEncontradoException(
                    "No se pudo registrar el producto en la base de datos",e);
        }

    }

    @Override 
    public void actualizar(Producto producto) throws ProductoNoEncontradoException {
    }
    @Override
    public void eliminar(String codigo) throws ProductoNoEncontradoException {
    }

    public Producto buscarPorCodigo(String codigo) throws ProductoNoEncontradoException {
        return null;
    }

    @Override
    public void agregarStock(String codigo, int cantidad) throws ProductoNoEncontradoException {
    }

    @Override
    public void descontarStock(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException {
    }

    @Override
    public int consultarStock(String codigo) throws ProductoNoEncontradoException {
        return 0;
    }

    @Override
    public List<Producto> listarProductos() {
        return obtenerTodos();
    }
}
