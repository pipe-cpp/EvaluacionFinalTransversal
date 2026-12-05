package cuarteto.proyectoexamen.modelo;

public class AguaEmbotellada extends Producto{

    private String tipoAgua;
    private String origen;

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        if ("purificada".equalsIgnoreCase(tipoAgua) ||
                "mineral".equalsIgnoreCase(tipoAgua) ||
                "saborizada".equalsIgnoreCase(tipoAgua)) {

            this.tipoAgua = tipoAgua.toLowerCase();
        } else {
            throw new IllegalArgumentException("Tipo de agua no valido");
        }
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    @Override
    public double calcularPrecio() {
        return calcularPrecio();

    }

    @Override
    public String obtenerDescripcion() {
        return obtenerDescripcion();
    }
}
