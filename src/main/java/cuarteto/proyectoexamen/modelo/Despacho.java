package cuarteto.proyectoexamen.modelo;

import java.util.Date;
import java.util.List;


public class Despacho {

    private String numeroDespacho;
    private Date fecha;
    private Cliente cliente;
    private List<DetalleDespacho> detalles;
    private EstadoDespacho estado;

    public Despacho() {

    }

}


