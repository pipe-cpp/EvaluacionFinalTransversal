package cuarteto.proyectoexamen.modelo;

import cuarteto.proyectoexamen.Excepciones.ExcepcionDespachoInvalido;
import cuarteto.proyectoexamen.Excepciones.ExcepcionStockInsuficiente;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Despacho {

    private String numeroDespacho;
    private LocalDate fecha;
    private Cliente cliente;
    private List<DetalleDespacho> detalles;
    private EstadoDespacho estado;

    public Despacho(String numeroDespacho, LocalDate fecha, Cliente cliente) {
        setNumeroDespacho(numeroDespacho);
        setFecha(fecha);
        setCliente(cliente);
        this.detalles = new ArrayList<>();
        this.estado = EstadoDespacho.PENDIENTE;
    }

    public String getNumeroDespacho() {
        return numeroDespacho;
    }

    public void setNumeroDespacho(String numeroDespacho) {
        if (numeroDespacho == null || numeroDespacho.isBlank()) {
            throw new IllegalArgumentException("El número de despacho no puede estar vacío.");
        }
        this.numeroDespacho = numeroDespacho;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo.");
        }
        this.cliente = cliente;
    }

    public List<DetalleDespacho> getDetalles() {
        return detalles;
    }

    public EstadoDespacho getEstado() {
        return estado;
    }

    public void agregarDetalle(Producto producto, int cantidad) throws DespachoInvalidoException {
        if (estado != EstadoDespacho.PENDIENTE) {
            throw new ExcepcionDespachoInvalido("Solo se pueden agregar productos a un despacho pendiente.");
        }
        if (producto == null) {
            throw new ExcepcionDespachoInvalido("El producto no puede ser nulo.");
        }
        if (cantidad <= 0) {
            throw new ExcepcionDespachoInvalido("La cantidad debe ser mayor que cero.");
        }
        DetalleDespacho detalle = new DetalleDespacho(producto, cantidad, producto.getPrecioUnitario());
        detalles.add(detalle);
    }

    public double calcularTotal() {
        double total = 0;
        for (DetalleDespacho detalle : detalles) {
            total += detalle.calcularSubtotal();
        }
        return total;
    }

    public int calcularTotalUnidades() {
        int total = 0;
        for (DetalleDespacho detalle : detalles) {
            total += detalle.getCantidad();
        }
        return total;
    }

    public void confirmarDespacho() throws DespachoInvalidoException, StockInsuficienteException {
        if (estado == EstadoDespacho.CONFIRMADO) {
            throw new DespachoInvalidoException("El despacho ya está confirmado.");
        }
        if (estado == EstadoDespacho.CANCELADO) {
            throw new DespachoInvalidoException("Un despacho cancelado no puede confirmarse.");
        }
        if (detalles.isEmpty()) {
            throw new ExcepcionDespachoInvalido("El despacho debe contener al menos un producto.");
        }
        for (DetalleDespacho detalle : detalles) {
            if (detalle.getProducto().getStock() < detalle.getCantidad()) {
                throw new ExcepcionStockInsuficiente(
                        "Stock insuficiente para el producto " + detalle.getProducto().getNombre() + ".");
            }
        }
        for (DetalleDespacho detalle : detalles) {
            detalle.getProducto().descontarStock(detalle.getCantidad());
        }
        estado = EstadoDespacho.CONFIRMADO;
    }

    public void cancelarDespacho() throws DespachoInvalidoException {
        if (estado == EstadoDespacho.CONFIRMADO) {
            throw new DespachoInvalidoException("Un despacho confirmado no puede cancelarse.");
        }
        if (estado == EstadoDespacho.CANCELADO) {
            throw new DespachoInvalidoException("El despacho ya está cancelado.");
        }
        estado = EstadoDespacho.CANCELADO;
    }
}
