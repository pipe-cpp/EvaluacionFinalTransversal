package cuarteto.proyectoexamen.repository;

import java.util.List;

import cuarteto.proyectoexamen.exception.ProductoNoEncontradoException;
import cuarteto.proyectoexamen.exception.StockInsuficienteException;
import cuarteto.proyectoexamen.model.Producto;

public interface GestionInventario {

    public void agregarStock(String codigo, int cantidad) throws ProductoNoEncontradoException;

    public void descontarStock(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException;

    public int consultarStock(String codigo) throws ProductoNoEncontradoException;

    public List<Producto> listarProductos();
}