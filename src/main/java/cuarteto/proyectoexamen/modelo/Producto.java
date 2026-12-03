package cuarteto.proyectoexamen.modelo;

public abstract class Producto {
    //atributos
    private String codigo;
    private String nombre;
    private double precioUnitario;
    private int stock;
    private int volumenMl;

    //constructores

    public Producto() {
    }

    public Producto(String codigo, String nombre, double precioUnitario, int stock, int volumenMl) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
        this.volumenMl = volumenMl;
    }
    //getters and setters

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    public void setVolumenMl(int volumenMl) {
        this.volumenMl = volumenMl;
    }
    //metodos abstractos

    public abstract void  calcularPrecio();
    public abstract void  obtenerDescripcion();

    //metodos
    public int agregarStock(){
        this.stock++;
        return this.stock;
    }
    public int descontarStock(){
        this.stock--;
        return this.stock;
    }



}
