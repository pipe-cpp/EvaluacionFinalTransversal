package cuarteto.proyectoexamen.controlador;

import cuarteto.proyectoexamen.modelo.Despacho;
import cuarteto.proyectoexamen.modelo.DetalleDespacho;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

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
    }

    public void cargarDespacho(Despacho despacho) {
    }

    @FXML
    private void onCerrar() {
    }
}
