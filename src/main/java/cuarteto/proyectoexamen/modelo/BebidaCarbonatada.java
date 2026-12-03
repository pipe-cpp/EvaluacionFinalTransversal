package cuarteto.proyectoexamen.modelo;

public class BebidaCarbonatada  extends Producto{

    private double nivelGasificacion;
    private String sabor;

    public BebidaCarbonatada() {
    }

    public BebidaCarbonatada(String codigo, String nombre, double precioUnitario, int stock, int volumenMl, double nivelGasificacion, String sabor) {
        super(codigo, nombre, precioUnitario, stock, volumenMl);
        this.nivelGasificacion = nivelGasificacion;
        this.sabor = sabor;
    }

    public double getNivelGasificacion() {
        return nivelGasificacion;
    }

    public void setNivelGasificacion(double nivelGasificacion) {
        this.nivelGasificacion = nivelGasificacion;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    @Override
    public void calcularPrecio() {


    }

    @Override
    public void obtenerDescripcion() {

    }
}
