package cuarteto.proyectoexamen.interfaces;

import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoNoEncontrado;
import cuarteto.proyectoexamen.Excepciones.ExcepcionStockInsuficiente;
import cuarteto.proyectoexamen.modelo.Producto;

import java.util.List;

public interface GestionInventario {

    public void agregarStock(String codigo, int cantidad) throws ExcepcionProductoNoEncontrado;

    public void descontarStock(String codigo, int cantidad)
            throws ExcepcionProductoNoEncontrado, ExcepcionStockInsuficiente;

     public String consultarStock(String codigo) throws ExcepcionProductoNoEncontrado;

    List<Producto> listarProductos();
}