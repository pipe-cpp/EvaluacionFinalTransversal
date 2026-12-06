package cuarteto.proyectoexamen.modelo;

public class BebidaNatural extends Producto{

    private double porcentajeFruta;
    private boolean contieneCorservantes;

    public BebidaNatural() {
    }

    public BebidaNatural(String codigo, String nombre, double precioUnitario, int stock, int volumenMl, double porcentajeFruta, boolean contieneCorservantes) {
        super(codigo, nombre, precioUnitario, stock, volumenMl);
        setPorcentajeFruta(porcentajeFruta);
        setContieneConservantes(contieneCorservantes);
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
        return contieneCorservantes;
    }

    public void setContieneConservantes(boolean contieneConservantes) {
        this.contieneCorservantes = contieneConservantes;
    }

    @Override
    public double calcularPrecio() {
        double frutaPorcentaje = getPorcentajeFruta();
        double precio = getPrecioUnitario();
        double ml = getVolumenMl();

        /*Formato de botella	suave (5% fruta)	 frutal (15% fruta)	néctar (30% fruta)	Jugo intenso (50% fruta)<--- datos recopilados de referencia
        1 litro                 50 g ($200)	         150 g ($600)	        300 g ($1.200)		500 g ($2.000)
        = calculo por ml app    $0.20                 $0.60                 $1.20               $2.00
        (es lineal a los gramos de fruta asi que hace falta un solo calculo para todos)-
         */
        return precio + (ml * frutaPorcentaje * 0.04);
    }

    @Override
    public String obtenerDescripcion() {
        return "Tipo: Bebida Natural, Precio: $"+calcularPrecio();
    }
}
