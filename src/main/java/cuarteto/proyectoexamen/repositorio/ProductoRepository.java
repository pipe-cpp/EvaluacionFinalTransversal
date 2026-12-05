package cuarteto.proyectoexamen.repositorio;

import cuarteto.proyectoexamen.Exepciones.ExcepcionProductoDuplicado;
import cuarteto.proyectoexamen.Exepciones.ExcepcionProductoNoEncontrado;
import cuarteto.proyectoexamen.Exepciones.ExcepcionStockInsuficiente;
import cuarteto.proyectoexamen.modelo.GestionInventario;
import cuarteto.proyectoexamen.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoRepository implements GestionInventario {

    // ---- Métodos propios del repositorio ----

    public List<Producto> obtenerTodos() {
        return new ArrayList<>();
    }

    public void registrar(Producto producto) throws ExcepcionProductoDuplicado {
    }

    public void actualizar(Producto producto) throws ExcepcionProductoNoEncontrado {
    }

    public void eliminar(String codigo) throws ExcepcionProductoNoEncontrado {
    }

    public Producto buscarPorCodigo(String codigo) throws ExcepcionProductoNoEncontrado {
        return null;
    }

    // ---- Implementación de GestionInventario ----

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
