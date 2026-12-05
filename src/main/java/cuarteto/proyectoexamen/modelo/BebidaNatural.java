package cuarteto.proyectoexamen.modelo;

public class BebidaNatural extends Producto{

    private double porcentajeFruta;
    private boolean contieneCorservantes;

    public BebidaNatural() {
    }

    public BebidaNatural(String codigo, String nombre, double precioUnitario, int stock, int volumenMl, double porcentajeFruta, boolean contieneCorservantes) {
        super(codigo, nombre, precioUnitario, stock, volumenMl);
        setPorcentajeFruta(porcentajeFruta);
        setContieneCorservantes(contieneCorservantes);
    }

    public double getPorcentajeFruta() {
        return porcentajeFruta;
    }

    public void setPorcentajeFruta(double porcentajeFruta) {
        this.porcentajeFruta = porcentajeFruta;
    }

    public boolean isContieneConservantes() {
        return contieneCorservantes;
    }

    public void setContieneCorservantes(boolean contieneCorservantes) {
        this.contieneCorservantes = contieneCorservantes;
    }

    @Override
    public double calcularPrecio() {
        return  calcularPrecio();
    }

    @Override
    public String obtenerDescripcion() {
        return obtenerDescripcion();
    }
}
