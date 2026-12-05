package cuarteto.proyectoexamen.repositorio;

import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoDuplicado;
import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoNoEncontrado;
import cuarteto.proyectoexamen.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoRepository {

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
}
