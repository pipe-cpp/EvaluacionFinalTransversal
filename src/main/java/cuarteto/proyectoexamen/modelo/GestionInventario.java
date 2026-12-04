package cuarteto.proyectoexamen.interfaces;

import java.util.List;

import cuarteto.proyectoexamen.modelo.Producto;

public interface GestionInventario {

    public void agregarStock(String codigo, int cantidad) throws ProductoNoEncontradoException;

    public void descontarStock(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException;

    public int consultarStock(String codigo) throws ProductoNoEncontradoException;

    public List<Producto> listarProductos();
}