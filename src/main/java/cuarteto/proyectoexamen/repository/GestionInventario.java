package cuarteto.proyectoexamen.repository;

import java.util.List;

import cuarteto.proyectoexamen.exceptions.ExcepcionProductoNoEncontrado;
import cuarteto.proyectoexamen.exceptions.ExcepcionStockInsuficiente;
import cuarteto.proyectoexamen.model.Producto;

public interface GestionInventario {

    public void agregarStock(String codigo, int cantidad) throws ExcepcionProductoNoEncontrado;

    public void descontarStock(String codigo, int cantidad)
            throws ExcepcionProductoNoEncontrado, ExcepcionStockInsuficiente;

    public int consultarStock(String codigo) throws ExcepcionProductoNoEncontrado;

    public List<Producto> listarProductos();
}