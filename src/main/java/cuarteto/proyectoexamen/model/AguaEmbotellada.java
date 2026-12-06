package cuarteto.proyectoexamen.model;

public class AguaEmbotellada extends Producto{

    private String tipoAgua;
    private String origen;

    public AguaEmbotellada() {
    }

    public AguaEmbotellada(String codigo, String nombre, double precioUnitario, int stock, int volumenMl, String tipoAgua, String origen) {
        super(codigo, nombre, precioUnitario, stock, volumenMl);
        setTipoAgua(tipoAgua);
        setOrigen(origen);
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        if(tipoAgua == null || tipoAgua.isBlank()){
            throw new IllegalArgumentException("El tipo de agua no puede estar vacío.");
        }
        if ("purificada".equalsIgnoreCase(tipoAgua) ||
                "mineral".equalsIgnoreCase(tipoAgua) ||
                "saborizada".equalsIgnoreCase(tipoAgua)) {

            this.tipoAgua = tipoAgua.trim().toLowerCase();
        } else {
            throw new IllegalArgumentException("Tipo de agua no valido");
        }
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        if (origen == null || origen.isBlank()) {throw new IllegalArgumentException("Origen de agua no puede estar vacio.");}
        this.origen = origen;
    }

    @Override
    public double calcularPrecio() {
         double precio = getPrecioUnitario();
        // datos recopilados basado en precios reales de mercado:
        // purificada (1L) = referencia exacta | mineral app +10% | saborizada app +35%
        if(tipoAgua==null){throw new IllegalStateException("Tipo de agua no está definido.");}
        if (tipoAgua.equals("purificada")) {
            return precio;
        } else if (tipoAgua.equals("mineral")) {
            return precio * 1.10;
        } else { // saborizada
            return precio * 1.35;
        }
    }

    @Override
    public String obtenerDescripcion() {
        return "Tipo: Agua Embotellada, Tipo de Agua: "+ getTipoAgua() + " ,Precio: " + calcularPrecio();
    }
}
