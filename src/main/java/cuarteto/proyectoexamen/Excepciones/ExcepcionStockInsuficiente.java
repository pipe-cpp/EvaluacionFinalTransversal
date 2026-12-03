package cuarteto.proyectoexamen.Excepciones;

public class ExcepcionStockInsuficiente extends RuntimeException {
    public ExcepcionStockInsuficiente(String message) {

        super(message);
    }
    public ExcepcionStockInsuficiente(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
