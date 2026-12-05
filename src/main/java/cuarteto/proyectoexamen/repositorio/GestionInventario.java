package cuarteto.proyectoexamen.repositorio;

import java.util.List;

import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoNoEncontrado;
import cuarteto.proyectoexamen.Excepciones.ExcepcionStockInsuficiente;
import cuarteto.proyectoexamen.modelo.Producto;

public interface GestionInventario {

    public void agregarStock(String codigo, int cantidad) throws ExcepcionProductoNoEncontrado;

    public void descontarStock(String codigo, int cantidad)
            throws ExcepcionProductoNoEncontrado, ExcepcionStockInsuficiente;

    public int consultarStock(String codigo) throws ExcepcionProductoNoEncontrado;

    public List<Producto> listarProductos();
}