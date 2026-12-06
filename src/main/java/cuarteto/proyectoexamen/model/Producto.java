package cuarteto.proyectoexamen.model;

import cuarteto.proyectoexamen.exception.StockInsuficienteException;

public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precioUnitario;
    private int stock;
    private int volumenMl;

    public Producto() {
    }

    public Producto(String codigo, String nombre, double precioUnitario, int stock, int volumenMl) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecioUnitario(precioUnitario);
        setStock(stock);
        setVolumenMl(volumenMl);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo.trim();
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if (nombre==null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        if (precioUnitario <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
        }
        this.precioUnitario = precioUnitario;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.stock = stock;
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    public void setVolumenMl(int volumenMl) {
        if (volumenMl <= 0) {
            throw new IllegalArgumentException("El volumen debe ser mayor que 0.");
        } else if (volumenMl != 350  && volumenMl != 500  && volumenMl != 1000
                && volumenMl != 1500 && volumenMl != 2000 && volumenMl != 3000) {
            throw new IllegalArgumentException("El volumen debe cumplir con los formatos de la empresa.");}
        this.volumenMl = volumenMl;
    }
    public abstract double calcularPrecio();
    public abstract String  obtenerDescripcion();

    public int agregarStock(int cantidad){
        if (cantidad<=0){
            throw new IllegalArgumentException("La cantidad a agregar debe ser mayor que 0.");
        }
        this.stock += cantidad;
        return this.stock;
    }
    public int descontarStock(int cantidad){
        if (cantidad<=0){
            throw new IllegalArgumentException("La cantidad a descontar debe ser mayor que 0.");
        }
        if (cantidad>this.stock){
            throw new StockInsuficienteException("Stock insuficiente,la cantidad a descontar no puede superar el Stock del producto");
        }
        this.stock-=cantidad;
        return this.stock;
    }
}