package cuarteto.proyectoexamen.modelo;

public class BebidaCarbonatada  extends Producto{

    private double nivelGasificacion;
    private String sabor;

    public BebidaCarbonatada() {
    }

    public BebidaCarbonatada(String codigo, String nombre, double precioUnitario, int stock, int volumenMl, double nivelGasificacion, String sabor) {
        super(codigo, nombre, precioUnitario, stock, volumenMl);
        setNivelGasificacion(nivelGasificacion);
        setSabor(sabor);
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
    public double calcularPrecio() {
        return 0;

        /*
Nivel de gasificación	Volúmenes de CO₂	Gramos de CO₂ en 500 ml	Costo insumo industrial
Suave (Light gas)	1,5 – 2,0 vol	~1,5 – 2,0 g	~$5
Estándar (Refresco)	2,5 – 3,5 vol	~2,5 – 3,4 g	~$10
Intenso (Strong gas) 4.0 - 5.0 vol  ~$15 */

    }

    @Override
    public String obtenerDescripcion() {
        return  null;
    }
}
