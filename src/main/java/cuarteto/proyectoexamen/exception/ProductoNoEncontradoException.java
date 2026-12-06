package cuarteto.proyectoexamen.exception;

public class ProductoNoEncontradoException extends RuntimeException {
    public ProductoNoEncontradoException(String message) {

        super(message);
    }

    public ProductoNoEncontradoException(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
