package cuarteto.proyectoexamen.controlador;

import cuarteto.proyectoexamen.Excepciones.ExcepcionProductoNoEncontrado;
import cuarteto.proyectoexamen.modelo.Despacho;
import cuarteto.proyectoexamen.modelo.Producto;
import cuarteto.proyectoexamen.repositorio.DespachoRepository;
import cuarteto.proyectoexamen.repositorio.ProductoRepository;

import javafx.application.Platform;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class MainController {

    private final ProductoRepository productoRepository = new ProductoRepository();
    private final DespachoRepository despachoRepository = new DespachoRepository();

    // Panel productos
    @FXML private VBox paneProductos;
    @FXML private TableView<Producto> tblProductos;
    @FXML private TableColumn<Producto, String> colProdCodigo;
    @FXML private TableColumn<Producto, String> colProdNombre;
    @FXML private TableColumn<Producto, String> colProdTipo;
    @FXML private TableColumn<Producto, String> colProdPrecio;
    @FXML private TableColumn<Producto, Integer> colProdStock;
    @FXML private TableColumn<Producto, Integer> colProdVolumen;

    // Panel despachos
    @FXML private VBox paneDespachos;
    @FXML private TableView<Despacho> tblDespachos;
    @FXML private TableColumn<Despacho, String> colDespNumero;
    @FXML private TableColumn<Despacho, String> colDespFecha;
    @FXML private TableColumn<Despacho, String> colDespCliente;
    @FXML private TableColumn<Despacho, String> colDespEstado;
    @FXML private TableColumn<Despacho, Integer> colDespUnidades;
    @FXML private TableColumn<Despacho, String> colDespMonto;

    // Panel inventario
    @FXML private VBox paneInventario;
    @FXML private TableView<Producto> tblInventario;
    @FXML private TableColumn<Producto, String> colInvCodigo;
    @FXML private TableColumn<Producto, String> colInvNombre;
    @FXML private TableColumn<Producto, String> colInvTipo;
    @FXML private TableColumn<Producto, Integer> colInvStock;
    @FXML private TableColumn<Producto, String> colInvPrecio;

    // Buscador
    @FXML private TextField txtBuscar;
    @FXML private Button btnBuscar;
    @FXML private Button btnMostrarTodos;

    // Mensajes
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
        configurarColumnasProductos();
        configurarColumnasDespachos();
        configurarColumnasInventario();

        tblDespachos.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                onVerDetalleDespacho();
            }
        });

        mostrarInfo("Bienvenido. Seleccione una operación.");
    }

    // ================================================================
    // OPERACIONES DEL MENÚ
    // ================================================================

    @FXML
    private void onRegistrarProducto() {
        abrirModal("registrar-producto-view.fxml", "Registrar Producto", null);
        refrescarProductos();
        refrescarInventario();
    }

    @FXML
    private void onListarProductos() {
        mostrarPane("productos");
        refrescarProductos();
        mostrarInfo("Listado de productos.");
    }

    @FXML
    private void onRegistrarProduccion() {
        abrirModal("registrar-produccion-view.fxml", "Registrar Producción", null);
        refrescarProductos();
        refrescarInventario();
    }

    @FXML
    private void onConsultarInventario() {
        mostrarPane("inventario");
        txtBuscar.clear();
        refrescarInventario();
        mostrarInfo("Consulte el inventario. Puede buscar por código o nombre.");
    }

    @FXML
    private void onCrearDespacho() {
        abrirModal("crear-despacho-view.fxml", "Gestionar Despacho", null);
        refrescarDespachos();
        refrescarProductos();
        refrescarInventario();
    }

    @FXML
    private void onAgregarProductosDespacho() {
        abrirModal("crear-despacho-view.fxml", "Agregar Productos a Despacho", null);
        refrescarDespachos();
        refrescarProductos();
        refrescarInventario();
    }

    @FXML
    private void onConfirmarDespacho() {
        abrirModal("crear-despacho-view.fxml", "Confirmar Despacho", null);
        refrescarDespachos();
        refrescarProductos();
        refrescarInventario();
    }

    @FXML
    private void onHistorialDespachos() {
        mostrarPane("despachos");
        refrescarDespachos();
        mostrarInfo("Historial de despachos. Doble clic sobre una fila para ver el detalle.");
    }

    @FXML
    private void onDetalleDespacho() {
        onVerDetalleDespacho();
    }

    @FXML
    private void onSalir() {
        Platform.exit();
    }

    // ================================================================
    // BOTONES DEL PANEL DE PRODUCTOS
    // ================================================================

    @FXML
    private void onEditarProducto() {
        Producto p = tblProductos.getSelectionModel().getSelectedItem();
        if (p == null) {
            mostrarError("Seleccione un producto para editar.");
            return;
        }
        abrirModal("registrar-producto-view.fxml", "Editar Producto", controller -> {
            if (controller instanceof RegistrarProductoController) {
                ((RegistrarProductoController) controller).configurar(p);
            }
        });
        refrescarProductos();
        refrescarInventario();
    }

    @FXML
    private void onEliminarProducto() {
        Producto p = tblProductos.getSelectionModel().getSelectedItem();
        if (p == null) {
            mostrarError("Seleccione un producto para eliminar.");
            return;
        }
        List<Despacho> despachos = despachoRepository.obtenerTodos();
        boolean asociado = despachos.stream()
                .flatMap(d -> d.getDetalles().stream())
                .anyMatch(det -> det.getProducto().getCodigo().equals(p.getCodigo()));
        if (asociado) {
            mostrarError("No se puede eliminar: el producto está asociado a un despacho.");
            return;
        }
        try {
            productoRepository.eliminar(p.getCodigo());
            refrescarProductos();
            refrescarInventario();
            mostrarExito("Producto eliminado: " + p.getNombre());
        } catch (ExcepcionProductoNoEncontrado e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onRefrescarProductos() {
        refrescarProductos();
        mostrarInfo("Listado actualizado.");
    }

    // ================================================================
    // BOTONES DEL PANEL DE DESPACHOS
    // ================================================================

    @FXML
    private void onVerDetalleDespacho() {
        Despacho d = tblDespachos.getSelectionModel().getSelectedItem();
        if (d == null) {
            mostrarError("Seleccione un despacho para ver su detalle.");
            return;
        }
        abrirDetalleDespacho(d);
    }

    @FXML
    private void onRefrescarDespachos() {
        refrescarDespachos();
        mostrarInfo("Historial actualizado.");
    }

    // ================================================================
    // BOTONES DEL PANEL DE INVENTARIO
    // ================================================================

    @FXML
    private void onBuscar() {
        String filtro = txtBuscar.getText();
        if (filtro == null || filtro.trim().isEmpty()) {
            mostrarError("Ingrese un código o nombre para buscar.");
            return;
        }
        String f = filtro.trim().toLowerCase();
        List<Producto> productos = productoRepository.obtenerTodos();
        List<Producto> filtrados = productos.stream()
                .filter(p -> p.getCodigo().toLowerCase().contains(f)
                        || p.getNombre().toLowerCase().contains(f))
                .collect(Collectors.toList());
        tblInventario.setItems(FXCollections.observableArrayList(filtrados));
        if (filtrados.isEmpty()) {
            mostrarInfo("No se encontraron coincidencias para: " + filtro);
        } else {
            mostrarInfo(filtrados.size() + " resultado(s) encontrado(s).");
        }
    }

    @FXML
    private void onMostrarTodos() {
        txtBuscar.clear();
        refrescarInventario();
        mostrarInfo("Mostrando todos los productos del inventario.");
    }

    @FXML
    private void onRefrescarInventario() {
        refrescarInventario();
        mostrarInfo("Inventario actualizado.");
    }

    // ================================================================
    // CONFIGURACIÓN DE COLUMNAS
    // ================================================================

    private void configurarColumnasProductos() {
        colProdCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colProdNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colProdTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClass().getSimpleName()));
        colProdPrecio.setCellValueFactory(c -> new SimpleStringProperty(formatearMoneda(c.getValue().getPrecioUnitario())));
        colProdStock.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getStock()));
        colProdVolumen.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getVolumenMl()));
        tblProductos.setPlaceholder(new Label("No hay productos para mostrar."));
    }

    private void configurarColumnasDespachos() {
        colDespNumero.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNumeroDespacho()));
        colDespFecha.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFecha().toString()));
        colDespCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getNombre()));
        colDespEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado().name()));
        colDespUnidades.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularTotalUnidades()));
        colDespMonto.setCellValueFactory(c -> new SimpleStringProperty(formatearMoneda(c.getValue().calcularTotal())));
        tblDespachos.setPlaceholder(new Label("No hay despachos para mostrar."));
    }

    private void configurarColumnasInventario() {
        colInvCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colInvNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colInvTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClass().getSimpleName()));
        colInvStock.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getStock()));
        colInvPrecio.setCellValueFactory(c -> new SimpleStringProperty(formatearMoneda(c.getValue().getPrecioUnitario())));
        tblInventario.setPlaceholder(new Label("No hay productos en inventario."));
    }

    // ================================================================
    // MOSTRAR / OCULTAR PANELES
    // ================================================================

    private void mostrarPane(String nombre) {
        boolean prod = "productos".equals(nombre);
        boolean desp = "despachos".equals(nombre);
        boolean inv = "inventario".equals(nombre);

        paneProductos.setVisible(prod);
        paneProductos.setManaged(prod);
        paneDespachos.setVisible(desp);
        paneDespachos.setManaged(desp);
        paneInventario.setVisible(inv);
        paneInventario.setManaged(inv);

        txtBuscar.setDisable(!inv);
        btnBuscar.setDisable(!inv);
        btnMostrarTodos.setDisable(!inv);
    }

    // ================================================================
    // CARGA DE DATOS
    // ================================================================

    private void refrescarProductos() {
        tblProductos.setItems(FXCollections.observableArrayList(productoRepository.obtenerTodos()));
    }

    private void refrescarDespachos() {
        tblDespachos.setItems(FXCollections.observableArrayList(despachoRepository.obtenerTodos()));
    }

    private void refrescarInventario() {
        tblInventario.setItems(FXCollections.observableArrayList(productoRepository.obtenerTodos()));
    }

    // ================================================================
    // NAVEGACIÓN MULTI-VENTANA
    // ================================================================

    @FunctionalInterface
    private interface ConfiguradorController {
        void configurar(Object controller);
    }

    private void abrirModal(String fxml, String titulo, ConfiguradorController configurador) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/cuarteto/proyectoexamen/view/" + fxml));
            Scene scene = new Scene(loader.load());
            if (configurador != null) {
                configurador.configurar(loader.getController());
            }
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(titulo);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (IOException e) {
            mostrarError("No se pudo abrir la ventana: " + e.getMessage());
        }
    }

    private void abrirDetalleDespacho(Despacho despacho) {
        abrirModal("detalle-despacho-view.fxml", "Detalle del Despacho", controller -> {
            try {
                controller.getClass()
                        .getMethod("cargarDespacho", Despacho.class)
                        .invoke(controller, despacho);
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("No se pudo cargar el despacho en su controlador.", e);
            }
        });
    }

    // ================================================================
    // APOYO
    // ================================================================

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