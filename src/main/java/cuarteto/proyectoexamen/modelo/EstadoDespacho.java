package cuarteto.proyectoexamen.modelo;

public class EstadoDespacho {
    private TipoEstadoDespacho estado;

    public EstadoDespacho(){
    }

    public EstadoDespacho(TipoEstadoDespacho estado) {
        this.estado = estado=TipoEstadoDespacho.PENDIENTE;
    }

    public TipoEstadoDespacho getEstado() {
        return estado;
    }

    public void setEstado(TipoEstadoDespacho estado) {
        this.estado = estado;
    }
}
