package cuarteto.proyectoexamen.modelo;

import cuarteto.proyectoexamen.Excepciones.ExcepcionStockInsuficiente;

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
        if (precioUnitario <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0."); //validacion precio unitario debe ser mayor que cero.
        }
        this.precioUnitario = precioUnitario;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo"); //validacion El stock inicial no puede ser negativo.
        }
        this.stock = stock;
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    public void setVolumenMl(int volumenMl) {
        if (volumenMl <= 0) {
            throw new IllegalArgumentException("El volumen debe ser mayor que 0."); //Validacion El volumen de los productos debe ser mayor que cero.
        }
        this.volumenMl = volumenMl;
    }

    //metodos abstractos

    public abstract void  calcularPrecio();
    public abstract void  obtenerDescripcion();

    //metodos
    public int agregarStock(int cantidad){
        if (cantidad > 0){
            this.stock += cantidad;
        } else {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        return this.stock;
    }
    public int descontarStock(int cantidad) throws ExcepcionStockInsuficiente {
        if (cantidad <= 0){
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        if (cantidad > stock){
            throw new ExcepcionStockInsuficiente("Stock insuficiente");
        }
        this.stock-= cantidad;
        return this.stock;
    }
}
