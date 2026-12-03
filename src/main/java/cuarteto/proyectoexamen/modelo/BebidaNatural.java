package cuarteto.proyectoexamen.modelo;

public class BebidaNatural extends Producto{

    private double porsentajeFruta;
    private boolean contieneCorserbantes;

    public BebidaNatural() {
    }

    public BebidaNatural(String codigo, String nombre, double precioUnitario, int stock, int volumenMl, double porsentajeFruta, boolean contieneCorserbantes) {
        super(codigo, nombre, precioUnitario, stock, volumenMl);
        setPorsentajeFruta(porsentajeFruta);
        setContieneCorserbantes(contieneCorserbantes);
        
    }

    public double getPorsentajeFruta() {
        return porsentajeFruta;
    }

    public void setPorsentajeFruta(double porsentajeFruta) {
        this.porsentajeFruta = porsentajeFruta;
    }

    public boolean isContieneCorserbantes() {
        return contieneCorserbantes;
    }

    public void setContieneCorserbantes(boolean contieneCorserbantes) {
        this.contieneCorserbantes = contieneCorserbantes;
    }

    @Override
    public void calcularPrecio() {

    }

    @Override
    public void obtenerDescripcion() {

    }
}
