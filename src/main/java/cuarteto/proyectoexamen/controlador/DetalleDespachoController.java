package cuarteto.proyectoexamen.controlador;

import cuarteto.proyectoexamen.modelo.Despacho;
import cuarteto.proyectoexamen.modelo.DetalleDespacho;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class DetalleDespachoController {

    @FXML private Label lblNumero;
    @FXML private Label lblFecha;
    @FXML private Label lblCliente;
    @FXML private Label lblEstado;

    @FXML private TableView<DetalleDespacho> tblDetalles;
    @FXML private TableColumn<DetalleDespacho, String> colDetProducto;
    @FXML private TableColumn<DetalleDespacho, Integer> colDetCantidad;
    @FXML private TableColumn<DetalleDespacho, String> colDetPrecioUnitario;
    @FXML private TableColumn<DetalleDespacho, String> colDetSubtotal;

    @FXML private Label lblTotalUnidades;
    @FXML private Label lblTotalMonto;

    @FXML
    private void initialize() {
        configurarColumnasDetalles();
    }

    public void cargarDespacho(Despacho despacho) {
        if (despacho == null) {
            return;
        }
        lblNumero.setText(despacho.getNumeroDespacho());
        lblFecha.setText(despacho.getFecha().toString());
        lblCliente.setText(despacho.getCliente().getNombre());
        lblEstado.setText(despacho.getEstado().name());
        tblDetalles.setItems(FXCollections.observableArrayList(despacho.getDetalles()));
        lblTotalUnidades.setText(String.valueOf(despacho.calcularTotalUnidades()));
        lblTotalMonto.setText(formatearMoneda(despacho.calcularTotal()));
    }

    @FXML
    private void onCerrar() {
        Stage stage = (Stage) lblNumero.getScene().getWindow();
        stage.close();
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
        tblDetalles.setPlaceholder(new Label("El despacho no tiene detalles."));
    }

    private String formatearMoneda(double valor) {
        return String.format("$%,.0f", valor);
    }
}
