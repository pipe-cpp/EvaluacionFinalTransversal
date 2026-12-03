package cuarteto.proyectoexamen.Excepciones;

public class ExcepcionProductoNoEncontrado extends RuntimeException {
    public ExcepcionProductoNoEncontrado(String message) {

        super(message);
    }

    public ExcepcionProductoNoEncontrado(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
