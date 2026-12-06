package cuarteto.proyectoexamen.model;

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
        if (nivelGasificacion <= 0 || nivelGasificacion > 6) {
            throw new IllegalArgumentException("El nivel de Gasificación debe ser mayor a 0 y menor o igual a 6 vol.");
        }
        this.nivelGasificacion = nivelGasificacion;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        if (sabor == null || sabor.isBlank()) {throw new IllegalArgumentException("El sabor del producto no puede estar vacío.");
        }
        this.sabor = sabor;
    }

    @Override
    public double calcularPrecio() {
        double gas = getNivelGasificacion();
        int ml = getVolumenMl();
        double recargo = 0;
        double precio = getPrecioUnitario();


        /*
            Formato de botella	Gas suave (1,5 – 2,0 vol)	Gas estándar (2,5 – 3,5 vol)	Gas intensa (4,0 – 4,5 vol) <---- datos recopilados de referencia
            1 litro (Doméstica)		          $150		    		$210			                	$270          =
            calculo de tarifa por ml app.     $0.15                 $0.21                               $0.27

            */
        if(gas>0 && gas<=2.0){ //Gas = suave
            recargo = ml * 0.15;}
        else if(gas>2.0 && gas<=4.0){
            recargo = ml * 0.21;}
        else if(gas>4.0 && gas<=6.0){
            recargo = ml * 0.27;}
        else{
            throw new IllegalArgumentException("Nivel de gas fuera de los estándares de la empresa.");
        }

        return precio + recargo;
    }

    @Override
    public String obtenerDescripcion() {
        return  "Tipo: Bebida Carbonatada, Sabor: " + getSabor() + " ,Precio: $" + calcularPrecio();
    }
}
