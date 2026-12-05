package cuarteto.proyectoexamen.controlador;

import java.time.LocalDate;

import cuarteto.proyectoexamen.modelo.Cliente;
import cuarteto.proyectoexamen.modelo.Despacho;
import cuarteto.proyectoexamen.modelo.DetalleDespacho;
import cuarteto.proyectoexamen.repositorio.ClienteRepository;
import cuarteto.proyectoexamen.repositorio.DespachoRepository;
import cuarteto.proyectoexamen.repositorio.ProductoRepository;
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
    }

    @FXML
    private void onEliminarDetalle() {
    }

    @FXML
    private void onConfirmarDespacho() {
    }

    @FXML
    private void onCancelarDespacho() {
    }

    @FXML
    private void onCerrar() {
    }

    private void cargarClientes() {
    }

    private void refrescarDetalles() {
    }

    private void actualizarTotales() {
    }

    private void mostrarExito(String mensaje) {
    }

    private void mostrarInfo(String mensaje) {
    }

    private void mostrarError(String mensaje) {
    }
}
