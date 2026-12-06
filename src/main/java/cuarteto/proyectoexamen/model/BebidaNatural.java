package cuarteto.proyectoexamen.model;

public class BebidaNatural extends Producto{

    private double porcentajeFruta;
    private boolean contieneConservantes;

    public BebidaNatural() {
    }

    public BebidaNatural(String codigo, String nombre, double precioUnitario, int stock, int volumenMl, double porcentajeFruta, boolean contieneConservantes) {
        super(codigo, nombre, precioUnitario, stock, volumenMl);
        setPorcentajeFruta(porcentajeFruta);
        setContieneConservantes(contieneConservantes);
    }

    public double getPorcentajeFruta() {
        return porcentajeFruta;
    }

    public void setPorcentajeFruta(double porcentajeFruta) {
        if(porcentajeFruta <= 0 || porcentajeFruta > 50){
            throw new IllegalArgumentException("Porcentaje fruta debe ser mayor que 0 y menor o igual a 50");
        }
        this.porcentajeFruta = porcentajeFruta;
    }

    public boolean isContieneConservantes() {
        return contieneConservantes;
    }

    public void setContieneConservantes(boolean contieneConservantes) {
        this.contieneConservantes = contieneConservantes;
    }

    @Override
    public double calcularPrecio() {
        double frutaPorcentaje = getPorcentajeFruta();
        double precio = getPrecioUnitario();
        double ml = getVolumenMl();

        return precio + (ml * frutaPorcentaje * 0.04);
    }

    @Override
    public String obtenerDescripcion() {
        return "Tipo: Bebida Natural, Precio: $"+calcularPrecio();
    }
}
