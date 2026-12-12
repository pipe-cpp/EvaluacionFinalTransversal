package cuarteto.proyectoexamen.controller;

import cuarteto.proyectoexamen.exception.ProductoNoEncontradoException;
import cuarteto.proyectoexamen.repository.ProductoRepository;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegistrarProduccionController {

    private final ProductoRepository productoRepository = new ProductoRepository();

    @FXML private TextField txtCodigo;
    @FXML private TextField txtCantidad;
    @FXML private Label lblStockActual;
    @FXML private Button btnAgregarStock;
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
        configurarListenerCodigo();
        inicializarEstado();
        mostrarInfo("Ingrese el código del producto y la cantidad a agregar.");
    }

    @FXML
    private void onAgregarStock() {
        String codigo = txtCodigo.getText();
        if (codigo == null || codigo.isBlank()) {
            mostrarError("Ingrese el código del producto.");
            return;
        }

        int cantidad;
        try {
            cantidad = leerEntero(txtCantidad.getText(), "La cantidad debe ser un número entero.");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }
        if (cantidad <= 0 || cantidad >= 100) {
            mostrarError("La cantidad debe ser mayor que cero y mayor a cien.");
            return;
        }

        try {
            productoRepository.agregarStock(codigo.trim(), cantidad);
            actualizarStockActual();
            txtCantidad.clear();
            mostrarExito("Stock actualizado: +" + cantidad + " unidades.");
        } catch (ProductoNoEncontradoException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onCerrar() {
        Stage stage = (Stage) lblMensaje.getScene().getWindow();
        stage.close();
    }

    private void configurarListenerCodigo() {
        txtCodigo.textProperty().addListener((obs, anterior, actual) -> actualizarStockActual());
    }

    private void inicializarEstado() {
        lblStockActual.setText("Stock actual: -");
    }

    private void actualizarStockActual() {
        String codigo = txtCodigo.getText();
        if (codigo == null || codigo.isBlank()) {
            lblStockActual.setText("Stock actual: -");
            return;
        }
        try {
            int stock = productoRepository.consultarStock(codigo.trim());
            lblStockActual.setText("Stock actual: " + stock);
        } catch (ProductoNoEncontradoException e) {
            lblStockActual.setText("Producto no encontrado");
        }
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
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