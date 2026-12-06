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

public class ProductoRepository implements GestionInventario,Gestionable{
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
            try {
                throw new SQLException("No se pudo registrar el producto en la base de datos",e);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }

    }

    @Override
    public void actualizar(Producto producto) throws ProductoNoEncontradoException {

        String sql = "UPDATE productos SET nombre=?,precio_unitario=?,"
                + "stock=?,volumen_ml=?,tipo=?,nivel_gasificacion=?,"
                + "sabor=?,porcentaje_fruta=?,contiene_conservantes=?,"
                + "tipo_agua=?,origen=? WHERE codigo=?";

        try(Connection conexion = ConexionBD.getConnection();
            PreparedStatement ps = conexion.prepareStatement(sql))
        {

            ps.setString(1,producto.getNombre());
            ps.setDouble(2,producto.getPrecioUnitario());
            ps.setInt(3,producto.getStock());
            ps.setInt(4,producto.getVolumenMl());

            if (producto instanceof BebidaCarbonatada)
            {
                BebidaCarbonatada carbonatada = (BebidaCarbonatada) producto;

                ps.setString(5,"CARBONATADA");
                ps.setDouble(6,carbonatada.getNivelGasificacion());
                ps.setString(7,carbonatada.getSabor());
                ps.setNull(8,Types.DECIMAL);
                ps.setNull(9,Types.BOOLEAN);
                ps.setNull(10,Types.VARCHAR);
                ps.setNull(11,Types.VARCHAR);

            } else if (producto instanceof BebidaNatural) {

                BebidaNatural natural = (BebidaNatural) producto;

                ps.setString(5,"NATURAL");
                ps.setNull(6,Types.DECIMAL);
                ps.setNull(7,Types.VARCHAR);
                ps.setDouble(8,natural.getPorcentajeFruta());
                ps.setBoolean(9,natural.isContieneConservantes());
                ps.setNull(10,Types.VARCHAR);
                ps.setNull(11,Types.VARCHAR);

            } else if (producto instanceof AguaEmbotellada) {

                AguaEmbotellada agua = (AguaEmbotellada) producto;

                ps.setString(5,"AGUA");
                ps.setNull(6,Types.DECIMAL);
                ps.setNull(7,Types.VARCHAR);
                ps.setNull(8,Types.DECIMAL);
                ps.setNull(9,Types.BOOLEAN);
                ps.setString(10,agua.getTipoAgua());
                ps.setString(11,agua.getOrigen());

            } else {
                throw new SQLException("Tipo de producto desconocido.");
            }

            ps.setString(12,producto.getCodigo());

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas == 0)
            {
                throw new ProductoNoEncontradoException(
                        "No existe un producto con el código "
                                + producto.getCodigo());
            }

        } catch(SQLException e)
        {
            try {
                throw new SQLException(
                        "No se pudo actualizar el producto en la base de datos",e);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }

    }
    @Override
    public void eliminar(String codigo) throws ProductoNoEncontradoException {

        String sql = "DELETE FROM productos WHERE codigo=?";

        try(Connection conexion = ConexionBD.getConnection();
            PreparedStatement ps = conexion.prepareStatement(sql))
        {

            ps.setString(1,codigo);

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas == 0)
            {
                throw new ProductoNoEncontradoException(
                        "No existe un producto con el código " + codigo);
            }

        } catch(SQLException e)
        {
            try {
                throw new SQLException(
                        "No se pudo eliminar el producto de la base de datos",e);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }

    }

    public Producto buscarPorCodigo(String codigo) throws ProductoNoEncontradoException {

        String sql = "SELECT * FROM productos WHERE codigo=?";

        try(Connection conexion = ConexionBD.getConnection();
            PreparedStatement ps = conexion.prepareStatement(sql))
        {

            ps.setString(1,codigo);

            try(ResultSet rs = ps.executeQuery())
            {

                if (rs.next())
                {
                    String nombre = rs.getString("nombre");
                    double precioUnitario = rs.getDouble("precio_unitario");
                    int stock = rs.getInt("stock");
                    int volumenMl = rs.getInt("volumen_ml");
                    String tipo = rs.getString("tipo");

                    if ("CARBONATADA".equals(tipo))
                    {
                        return new BebidaCarbonatada(
                                codigo,
                                nombre,
                                precioUnitario,
                                stock,
                                volumenMl,
                                rs.getDouble("nivel_gasificacion"),
                                rs.getString("sabor"));

                    } else if ("NATURAL".equals(tipo)) {

                        return new BebidaNatural(
                                codigo,
                                nombre,
                                precioUnitario,
                                stock,
                                volumenMl,
                                rs.getDouble("porcentaje_fruta"),
                                rs.getBoolean("contiene_conservantes"));

                    } else if ("AGUA".equals(tipo)) {

                        return new AguaEmbotellada(
                                codigo,
                                nombre,
                                precioUnitario,
                                stock,
                                volumenMl,
                                rs.getString("tipo_agua"),
                                rs.getString("origen"));

                    } else {
                        throw new SQLException("Tipo de producto desconocido.");
                    }

                } else {

                    throw new ProductoNoEncontradoException(
                            "No existe un producto con el código " + codigo);
                }

            }

        } catch(SQLException e)
        {
            try {
                throw new SQLException(
                        "No se pudo buscar el producto en la base de datos",e);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }

    }


    @Override
    public void agregarStock(String codigo, int cantidad) throws ProductoNoEncontradoException {

            if (cantidad <= 0)
            {
                throw new IllegalArgumentException(
                        "La cantidad a agregar debe ser mayor que 0.");
            }

            String sql = "UPDATE productos SET stock=stock+? WHERE codigo=?";

            try(Connection conexion = ConexionBD.getConnection();
                PreparedStatement ps = conexion.prepareStatement(sql))
            {

                ps.setInt(1,cantidad);
                ps.setString(2,codigo);

                int filasAfectadas = ps.executeUpdate();

                if (filasAfectadas == 0)
                {
                    throw new ProductoNoEncontradoException(
                            "No existe un producto con el código " + codigo);
                }

            } catch(SQLException e)
            {
                try {
                    throw new SQLException(
                            "No se pudo agregar stock al producto",e);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }

        }
    }

@Override
public void descontarStock(String codigo, int cantidad) {

    if (cantidad <= 0)
    {
        throw new IllegalArgumentException(
                "La cantidad a descontar debe ser mayor que 0.");
    }

    String sql = "UPDATE productos SET stock=stock-? "
            + "WHERE codigo=? AND stock>=?";

    try(Connection conexion = ConexionBD.getConnection();
        PreparedStatement ps = conexion.prepareStatement(sql))
    {

        ps.setInt(1,cantidad);
        ps.setString(2,codigo);
        ps.setInt(3,cantidad);

        int filasAfectadas = ps.executeUpdate();

        if (filasAfectadas == 0)
        {
            String consulta = "SELECT codigo FROM productos WHERE codigo=?";

            try(PreparedStatement psConsulta = conexion.prepareStatement(consulta))
            {
                psConsulta.setString(1,codigo);

                try(ResultSet rs = psConsulta.executeQuery())
                {
                    if (!rs.next())
                    {
                        throw new RuntimeException(
                                "No existe un producto con el código ");
                    }

                    throw new StockInsuficienteException(
                            "Stock insuficiente para el producto ");
                }
            }
        }

    } catch(SQLException e)
    {
        throw new RuntimeException(
                "No se pudo descontar stock al producto",e);
    }

}
    @Override
    public int consultarStock(String codigo) throws ProductoNoEncontradoException {

    }

    @Override
    public List<Producto> listarProductos() {
        return obtenerTodos();
    }


