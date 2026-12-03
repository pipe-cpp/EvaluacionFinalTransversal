package cuarteto.proyectoexamen.Excepciones;

public class ExcepcionProductoDuplicado extends RuntimeException {
    public ExcepcionProductoDuplicado(String message) {

        super(message);
    }
    public ExcepcionProductoDuplicado(String mensaje, Throwable causa){
        super(mensaje, causa);
    }

}
