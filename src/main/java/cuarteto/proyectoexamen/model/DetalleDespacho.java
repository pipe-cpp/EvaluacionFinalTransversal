package cuarteto.proyectoexamen.model;

import cuarteto.proyectoexamen.exception.DespachoInvalidoException;

public class DetalleDespacho {

    private Producto producto;
    private int cantidad;
    private double precioUnitario;

    public DetalleDespacho() {
    }

    public DetalleDespacho(Producto producto, int cantidad, double precioUnitario) {
        setProducto(producto);
        setCantidad(cantidad);
        setPrecioUnitario(precioUnitario);
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        if (precioUnitario <= 0) {
            throw new IllegalArgumentException("El precio unitario debe ser mayor que cero.");
        }
        this.precioUnitario = precioUnitario;
    }

    public double calcularSubtotal() {
        return precioUnitario * cantidad;
    }

    public void validarCantidad() throws DespachoInvalidoException {
        if (cantidad <= 0) {
            throw new DespachoInvalidoException("La cantidad del detalle debe ser mayor que cero.");
        }
    }
}

