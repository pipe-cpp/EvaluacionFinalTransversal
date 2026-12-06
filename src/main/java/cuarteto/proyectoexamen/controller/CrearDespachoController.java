package cuarteto.proyectoexamen.controller;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import cuarteto.proyectoexamen.exception.StockInsuficienteException;
import cuarteto.proyectoexamen.exception.DespachoInvalidoException;
import cuarteto.proyectoexamen.exception.ProductoNoEncontradoException;
import cuarteto.proyectoexamen.model.Cliente;
import cuarteto.proyectoexamen.model.Despacho;
import cuarteto.proyectoexamen.model.DetalleDespacho;
import cuarteto.proyectoexamen.model.Producto;
import cuarteto.proyectoexamen.repository.ClienteRepository;
import cuarteto.proyectoexamen.repository.DespachoRepository;
import cuarteto.proyectoexamen.repository.ProductoRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class CrearDespachoController {

    private final ProductoRepository productoRepository = new ProductoRepository();
    private final DespachoRepository despachoRepository = new DespachoRepository();
    private final ClienteRepository clienteRepository = new ClienteRepository();

    private Despacho despachoActual;

    @FXML private TextField txtNumeroDespacho;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<Cliente> cbCliente;
    @FXML private Label lblEstado;

    @FXML private TextField txtCodigoProducto;
    @FXML private TextField txtCantidad;
    @FXML private Button btnAgregarProducto;

    @FXML private TableView<DetalleDespacho> tblDetalles;
    @FXML private TableColumn<DetalleDespacho, String> colDetProducto;
    @FXML private TableColumn<DetalleDespacho, Integer> colDetCantidad;
    @FXML private TableColumn<DetalleDespacho, String> colDetPrecioUnitario;
    @FXML private TableColumn<DetalleDespacho, String> colDetSubtotal;

    @FXML private Label lblTotalUnidades;
    @FXML private Label lblTotalMonto;

    @FXML private Button btnEliminarDetalle;
    @FXML private Button btnConfirmar;
    @FXML private Button btnCancelarDespacho;
    @FXML private Label lblMensaje;

    
    @FXML
    private void initialize() {
        configurarColumnasDetalles();
        configurarComboClientes();
        inicializarEstado();
        mostrarInfo("Complete los datos del despacho y agregue al menos un producto.");
    }

    private void configurarColumnasDetalles() {
        colDetProducto.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getProducto().getNombre()));
        colDetCantidad.setCellValueFactory(c ->
                new SimpleObjectProperty<>(c.getValue().getCantidad()));
        colDetPrecioUnitario.setCellValueFactory(c ->
                new SimpleStringProperty(formatearMoneda(c.getValue().getPrecioUnitario())));
        colDetSubtotal.setCellValueFactory(c ->
                new SimpleStringProperty(formatearMoneda(c.getValue().calcularSubtotal())));
        tblDetalles.setPlaceholder(new Label("No hay productos en el despacho."));
    }

    private String formatearMoneda(double monto) {
        return String.format("$%,.0f", monto);
    }

    private void configurarComboClientes() {
        cbCliente.setItems(FXCollections.observableArrayList(clienteRepository.obtenerTodos()));
        cbCliente.setConverter(new StringConverter<Cliente>() {
            @Override
            public String toString(Cliente cliente) {
                return cliente == null ? "" : cliente.getRut() + " - " + cliente.getNombre();
            }
            @Override
            public Cliente fromString(String string) {
                return null;
            }
        });
        cbCliente.setCellFactory(lv -> new ListCell<Cliente>() {
            @Override
            protected void updateItem(Cliente cliente, boolean empty) {
                super.updateItem(cliente, empty);
                setText(empty || cliente == null ? "" : cliente.getRut() + " - " + cliente.getNombre());
            }
        });
    }

    private void inicializarEstado() {
        dpFecha.setValue(LocalDate.now());
        lblEstado.setText("PENDIENTE");
        lblTotalUnidades.setText("0");
        lblTotalMonto.setText("$0");
        despachoActual = null;
        btnConfirmar.setDisable(true);
        btnCancelarDespacho.setDisable(true);
        btnEliminarDetalle.setDisable(true);
    }

    @FXML
    private void onAgregarProducto() {
        if (despachoActual == null) {
            try {
                despachoActual = crearDespachoDesdeCabecera();
                lblEstado.setText(despachoActual.getEstado().name());
            } catch (IllegalArgumentException e) {
                mostrarError(e.getMessage());
                return;
            }
        }

        int cantidad;
        try {
            cantidad = leerEntero(txtCantidad.getText(), "La cantidad debe ser un número entero.");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }
        if (cantidad <= 0) {
            mostrarError("La cantidad debe ser mayor que cero.");
            return;
        }

        String codigo = txtCodigoProducto.getText();
        if (codigo == null || codigo.isBlank()) {
            mostrarError("Ingrese el código del producto.");
            return;
        }

        Producto producto;
        try {
            producto = productoRepository.buscarPorCodigo(codigo.trim());
        } catch (ProductoNoEncontradoException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            despachoActual.agregarDetalle(producto, cantidad);
        } catch (DespachoInvalidoException e) {
            mostrarError(e.getMessage());
            return;
        }

        refrescarDetalles();
        actualizarTotales();
        txtCodigoProducto.clear();
        txtCantidad.clear();
        btnConfirmar.setDisable(false);
        btnCancelarDespacho.setDisable(false);
        btnEliminarDetalle.setDisable(false);
        mostrarExito("Producto agregado: " + producto.getNombre() + " x " + cantidad);
    }

    private Despacho crearDespachoDesdeCabecera() {
        String numero = txtNumeroDespacho.getText();
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Ingrese el número de despacho.");
        }
        LocalDate fecha = dpFecha.getValue();
        if (fecha == null) {
            throw new IllegalArgumentException("Seleccione una fecha para el despacho.");
        }
        Cliente cliente = cbCliente.getValue();
        if (cliente == null) {
            throw new IllegalArgumentException("Seleccione un cliente para el despacho.");
        }
        return new Despacho(numero.trim(), fecha, cliente);
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    @FXML
    private void refrescarDetalles() {
        tblDetalles.setItems(FXCollections.observableArrayList(despachoActual.getDetalles()));
    }
    @FXML
    private void actualizarTotales() {
        if (despachoActual == null) {
            lblTotalUnidades.setText("0");
            lblTotalMonto.setText("$0");
            return;
        }
        lblTotalUnidades.setText(String.valueOf(despachoActual.calcularTotalUnidades()));
        lblTotalMonto.setText(formatearMoneda(despachoActual.calcularTotal()));
    }

    @FXML
    private void onEliminarDetalle() {
        if (despachoActual == null
                || despachoActual.getEstado() != cuarteto.proyectoexamen.model.EstadoDespacho.PENDIENTE) {
            mostrarError("No hay un despacho pendiente para editar.");
            return;
        }
        DetalleDespacho seleccionado = tblDetalles.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un producto para eliminar.");
            return;
        }
        despachoActual.getDetalles().remove(seleccionado);
        refrescarDetalles();
        actualizarTotales();
        btnEliminarDetalle.setDisable(despachoActual.getDetalles().isEmpty());
        btnConfirmar.setDisable(despachoActual.getDetalles().isEmpty());
        mostrarInfo("Producto eliminado del despacho.");
    }

    @FXML
    private void onConfirmarDespacho() {
        if (despachoActual == null) {
            mostrarError("No hay un despacho para confirmar.");
            return;
        }

        try {
            despachoActual.confirmarDespacho();
        } catch (StockInsuficienteException e) {
            mostrarError(e.getMessage());
            return;
        } catch (DespachoInvalidoException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            despachoRepository.registrar(despachoActual);
            Set<Producto> afectados = new HashSet<>();
            for (DetalleDespacho detalle : despachoActual.getDetalles()) {
                afectados.add(detalle.getProducto());
            }
            for (Producto producto : afectados) {
                productoRepository.actualizar(producto);
            }
        } catch (RuntimeException e) {
            mostrarError("No se pudo guardar el despacho: " + e.getMessage());
            return;
        }

        lblEstado.setText(despachoActual.getEstado().name());
        bloquearEdicion();
        mostrarExito("Despacho " + despachoActual.getNumeroDespacho() + " confirmado correctamente.");
    }

    private void bloquearEdicion() {
        txtNumeroDespacho.setDisable(true);
        dpFecha.setDisable(true);
        cbCliente.setDisable(true);
        txtCodigoProducto.setDisable(true);
        txtCantidad.setDisable(true);
        btnAgregarProducto.setDisable(true);
        btnEliminarDetalle.setDisable(true);
        btnConfirmar.setDisable(true);
        btnCancelarDespacho.setDisable(true);
    }

    @FXML
    private void onCancelarDespacho() {
        if (despachoActual == null) {
            mostrarError("No hay un despacho para cancelar.");
            return;
        }

        try {
            despachoActual.cancelarDespacho();
        } catch (DespachoInvalidoException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            despachoRepository.registrar(despachoActual);
        } catch (RuntimeException e) {
            mostrarError("No se pudo guardar el despacho cancelado: " + e.getMessage());
            return;
        }

        lblEstado.setText(despachoActual.getEstado().name());
        bloquearEdicion();
        mostrarExito("Despacho " + despachoActual.getNumeroDespacho() + " cancelado.");
    }

    @FXML
    private void onCerrar() {
        Stage stage = (Stage) lblMensaje.getScene().getWindow();
        stage.close();
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }
}
