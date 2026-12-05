package cuarteto.proyectoexamen.controlador;

import cuarteto.proyectoexamen.modelo.Producto;
import cuarteto.proyectoexamen.repositorio.ProductoRepository;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RegistrarProductoController {

    private final ProductoRepository productoRepository = new ProductoRepository();
    private Producto enEdicion;

    @FXML private Label lblTitulo;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private TextField txtVolumen;
    @FXML private TextField txtNivelGasificacion;
    @FXML private TextField txtSabor;
    @FXML private TextField txtPorcentajeFruta;
    @FXML private CheckBox chkConservantes;
    @FXML private ComboBox<String> cbTipoAgua;
    @FXML private TextField txtOrigen;
    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelar;
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
    }

    public void configurar(Producto producto) {
    }

    @FXML
    private void onRegistrar() {
    }

    @FXML
    private void onCancelar() {
    }

    @FXML
    private void onCerrar() {
    }

    private void actualizarCamposPorTipo() {
    }

    private void limpiarFormulario() {
    }

    private void mostrarExito(String mensaje) {
    }

    private void mostrarInfo(String mensaje) {
    }

    private void mostrarError(String mensaje) {
    }
}