package cuarteto.proyectoexamen.repositorio;
import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoDuplicado;
import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoNoEncontrado;
import cuarteto.proyectoexamen.Excepciones.ExcepcionStockInsuficiente;
import cuarteto.proyectoexamen.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoRepository implements GestionInventario,Gestionable {

    public List<Producto> obtenerTodos() {


        return new ArrayList<>();
    }
    @Override
    public void registrar(Producto producto) throws ExcepcionProductoDuplicado {
    }
    @Override 
    public void actualizar(Producto producto) throws ExcepcionProductoNoEncontrado {
    }
    @Override
    public void eliminar(String codigo) throws ExcepcionProductoNoEncontrado {
    }

    public Producto buscarPorCodigo(String codigo) throws ExcepcionProductoNoEncontrado {
        return null;
    }

    @Override
    public void agregarStock(String codigo, int cantidad) throws ExcepcionProductoNoEncontrado {
    }

    @Override
    public void descontarStock(String codigo, int cantidad)
            throws ExcepcionProductoNoEncontrado, ExcepcionStockInsuficiente {
    }

    @Override
    public int consultarStock(String codigo) throws ExcepcionProductoNoEncontrado {
        return 0;
    }

    @Override
    public List<Producto> listarProductos() {
        return obtenerTodos();
    }
}
