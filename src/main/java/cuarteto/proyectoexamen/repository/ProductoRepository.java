package cuarteto.proyectoexamen.repository;
import cuarteto.proyectoexamen.exception.ProductoDuplicadoException;
import cuarteto.proyectoexamen.exception.ProductoNoEncontradoException;
import cuarteto.proyectoexamen.exception.StockInsuficienteException;
import cuarteto.proyectoexamen.model.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoRepository implements GestionInventario,Gestionable {

    private List<Producto> obtenerTodos() {
        return new ArrayList<>();
    }
    @Override
    public void registrar(Producto producto) throws ProductoDuplicadoException {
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
