package cuarteto.proyectoexamen.interfaces;

import java.util.List;

import cuarteto.proyectoexamen.modelo.Producto;

public interface GestionInventario {

    public void agregarStock(String codigo, int cantidad);

    public void descontarStock(String codigo, int cantidad);

    public String consultarStock(String codigo);

    public List<Producto> listarProductos();
}
