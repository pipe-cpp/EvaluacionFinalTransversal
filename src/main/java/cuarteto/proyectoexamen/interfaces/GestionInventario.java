package cuarteto.proyectoexamen.interfaces;

import exception.ProductoNoEncontradoException;
import exception.StockInsuficienteException;
import model.Producto;

import java.util.List;

public interface GestionInventario {

    void agregarStock(String codigo, int cantidad) throws ProductoNoEncontradoException;

    void descontarStock(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException;

    int consultarStock(String codigo) throws ProductoNoEncontradoException;

    List<Producto> listarProductos();
}