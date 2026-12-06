package cuarteto.proyectoexamen.controlador;

import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoDuplicado;
import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoNoEncontrado;
import cuarteto.proyectoexamen.modelo.AguaEmbotellada;
import cuarteto.proyectoexamen.modelo.BebidaCarbonatada;
import cuarteto.proyectoexamen.modelo.BebidaNatural;
import cuarteto.proyectoexamen.modelo.Producto;
import cuarteto.proyectoexamen.repositorio.ProductoRepository;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegistrarProductoController {

    private static final String TIPO_CARBONATADA = "Carbonatada";
    private static final String TIPO_NATURAL = "Natural";
    private static final String TIPO_AGUA = "Agua";

    private final ProductoRepository productoRepository = new ProductoRepository();

    private Producto enEdicion;

    @FXML private Label lblTitulo;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private ComboBox<Integer> cbVolumen;
    @FXML private TextField txtNivelGasificacion;
    @FXML private TextField txtSabor;
    @FXML private TextField txtPorcentajeFruta;
    @FXML private CheckBox chkConservantes;
    @FXML private ComboBox<String> cbTipoAgua;
    @FXML private TextField txtOrigen;
    @FXML private Label lblPrecioCalculado;
    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelar;
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
        configurarComboTipos();
        configurarComboTipoAgua();
        configurarComboVolumen();
        configurarListenersPrecio();
        limpiarFormulario();
        mostrarInfo("Complete los datos del producto.");
    }

    public void configurar(Producto producto) {
        enEdicion = producto;
        cbTipo.setValue(obtenerTipo(producto));
        cbTipo.setDisable(true);
        txtCodigo.setText(producto.getCodigo());
        txtCodigo.setDisable(true);
        txtNombre.setText(producto.getNombre());
        txtPrecio.setText(String.valueOf(producto.getPrecioUnitario()));
        txtStock.setText(String.valueOf(producto.getStock()));
        cbVolumen.setValue(producto.getVolumenMl());
        if (producto instanceof BebidaCarbonatada bc) {
            txtNivelGasificacion.setText(String.valueOf(bc.getNivelGasificacion()));
            txtSabor.setText(bc.getSabor());
        } else if (producto instanceof BebidaNatural bn) {
            txtPorcentajeFruta.setText(String.valueOf(bn.getPorcentajeFruta()));
            chkConservantes.setSelected(bn.isContieneConservantes());
        } else if (producto instanceof AguaEmbotellada ae) {
            cbTipoAgua.setValue(ae.getTipoAgua());
            txtOrigen.setText(ae.getOrigen());
        }
        lblTitulo.setText("Editar Producto");
        btnRegistrar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        actualizarPrecioCalculado();
        mostrarInfo("Editando " + producto.getNombre() + ". Modifique los datos y guarde los cambios.");
    }

    @FXML
    private void onRegistrar() {
        Producto producto;
        try {
            producto = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            if (enEdicion == null) {
                productoRepository.registrar(producto);
            } else {
                productoRepository.actualizar(producto);
            }
            onCerrar();
        } catch (ExcepcionProductoDuplicado e) {
            mostrarError(e.getMessage());
        } catch (ExcepcionProductoNoEncontrado e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        mostrarInfo("Operación cancelada.");
    }

    @FXML
    private void onCerrar() {
        Stage stage = (Stage) lblMensaje.getScene().getWindow();
        stage.close();
    }

    private void configurarComboTipos() {
        cbTipo.setItems(FXCollections.observableArrayList(
                TIPO_CARBONATADA, TIPO_NATURAL, TIPO_AGUA));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
    }

    private void configurarComboTipoAgua() {
        cbTipoAgua.setItems(FXCollections.observableArrayList(
                "purificada", "mineral", "saborizada"));
    }

    private void configurarComboVolumen() {
        cbVolumen.setItems(FXCollections.observableArrayList(
                350, 500, 1000, 1500, 2000, 3000));
    }

    private void configurarListenersPrecio() {
        cbVolumen.valueProperty().addListener((obs, a, b) -> actualizarPrecioCalculado());
        txtPrecio.textProperty().addListener((obs, a, b) -> actualizarPrecioCalculado());
        txtNivelGasificacion.textProperty().addListener((obs, a, b) -> actualizarPrecioCalculado());
        txtSabor.textProperty().addListener((obs, a, b) -> actualizarPrecioCalculado());
        txtPorcentajeFruta.textProperty().addListener((obs, a, b) -> actualizarPrecioCalculado());
        chkConservantes.selectedProperty().addListener((obs, a, b) -> actualizarPrecioCalculado());
        cbTipoAgua.valueProperty().addListener((obs, a, b) -> actualizarPrecioCalculado());
        txtOrigen.textProperty().addListener((obs, a, b) -> actualizarPrecioCalculado());
    }

    private void actualizarCamposPorTipo() {
        String tipo = cbTipo.getValue();
        boolean esCarbonatada = TIPO_CARBONATADA.equals(tipo);
        boolean esNatural = TIPO_NATURAL.equals(tipo);
        boolean esAgua = TIPO_AGUA.equals(tipo);
        txtNivelGasificacion.setDisable(!esCarbonatada);
        txtSabor.setDisable(!esCarbonatada);
        txtPorcentajeFruta.setDisable(!esNatural);
        chkConservantes.setDisable(!esNatural);
        cbTipoAgua.setDisable(!esAgua);
        txtOrigen.setDisable(!esAgua);
        actualizarPrecioCalculado();
    }

    private void actualizarPrecioCalculado() {
        try {
            Producto temporal = crearDesdeFormulario();
            lblPrecioCalculado.setText(formatearMoneda(temporal.calcularPrecio()));
        } catch (IllegalArgumentException e) {
            lblPrecioCalculado.setText("-");
        }
    }

    private void limpiarFormulario() {
        enEdicion = null;
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtCodigo.setDisable(false);
        txtCodigo.clear();
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
        cbVolumen.setValue(null);
        txtNivelGasificacion.clear();
        txtSabor.clear();
        txtPorcentajeFruta.clear();
        chkConservantes.setSelected(false);
        cbTipoAgua.setValue(null);
        txtOrigen.clear();
        lblPrecioCalculado.setText("-");
        lblTitulo.setText("Registrar Producto");
        btnRegistrar.setText("Registrar");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
    }

    private Producto crearDesdeFormulario() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Seleccione un tipo de producto.");
        }
        String codigo = txtCodigo.getText();
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Ingrese el código del producto.");
        }
        String nombre = txtNombre.getText();
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Ingrese el nombre del producto.");
        }
        double precio = leerDecimal(txtPrecio.getText(), "El precio debe ser un número.");
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        int stock = leerEntero(txtStock.getText(), "El stock debe ser un número entero.");
        if (stock < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }
        Integer volumen = cbVolumen.getValue();
        if (volumen == null) {
            throw new IllegalArgumentException("Seleccione un volumen para el producto.");
        }

        if (TIPO_CARBONATADA.equals(tipo)) {
            double nivelGasificacion = leerDecimal(txtNivelGasificacion.getText(),
                    "El nivel de gasificación debe ser un número.");
            String sabor = txtSabor.getText();
            if (sabor == null || sabor.isBlank()) {
                throw new IllegalArgumentException("Ingrese el sabor de la bebida.");
            }
            return new BebidaCarbonatada(codigo.trim(), nombre.trim(), precio, stock, volumen,
                    nivelGasificacion, sabor.trim());
        }
        if (TIPO_NATURAL.equals(tipo)) {
            double porcentajeFruta = leerDecimal(txtPorcentajeFruta.getText(),
                    "El porcentaje de fruta debe ser un número.");
            boolean conservantes = chkConservantes.isSelected();
            return new BebidaNatural(codigo.trim(), nombre.trim(), precio, stock, volumen,
                    porcentajeFruta, conservantes);
        }
        String tipoAgua = cbTipoAgua.getValue();
        if (tipoAgua == null) {
            throw new IllegalArgumentException("Seleccione un tipo de agua.");
        }
        String origen = txtOrigen.getText();
        if (origen == null || origen.isBlank()) {
            throw new IllegalArgumentException("Ingrese el origen del agua.");
        }
        return new AguaEmbotellada(codigo.trim(), nombre.trim(), precio, stock, volumen,
                tipoAgua, origen.trim());
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private double leerDecimal(String texto, String mensajeError) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private String obtenerTipo(Producto producto) {
        if (producto instanceof BebidaCarbonatada) {
            return TIPO_CARBONATADA;
        }
        if (producto instanceof BebidaNatural) {
            return TIPO_NATURAL;
        }
        return TIPO_AGUA;
    }

    private String formatearMoneda(double valor) {
        return String.format("$%,.0f", valor);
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