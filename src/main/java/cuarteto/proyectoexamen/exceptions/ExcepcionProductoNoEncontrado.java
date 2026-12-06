package cuarteto.proyectoexamen.exceptions;

public class ExcepcionProductoNoEncontrado extends RuntimeException {
    public ExcepcionProductoNoEncontrado(String message) {

        super(message);
    }

    public ExcepcionProductoNoEncontrado(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
