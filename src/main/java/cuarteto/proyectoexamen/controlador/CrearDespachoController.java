package cuarteto.proyectoexamen.controlador;

import cuarteto.proyectoexamen.modelo.Cliente;
import cuarteto.proyectoexamen.modelo.Despacho;
import cuarteto.proyectoexamen.modelo.DetalleDespacho;
import cuarteto.proyectoexamen.repositorio.ClienteRepository;
import cuarteto.proyectoexamen.repositorio.DespachoRepository;
import cuarteto.proyectoexamen.repositorio.ProductoRepository;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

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
