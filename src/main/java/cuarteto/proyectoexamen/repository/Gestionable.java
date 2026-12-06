package cuarteto.proyectoexamen.repository
;

import cuarteto.proyectoexamen.model.Producto;

public interface Gestionable {

    public void registrar(Producto producto);
    public void actualizar(Producto producto);
    public void eliminar(String codigo);
}
