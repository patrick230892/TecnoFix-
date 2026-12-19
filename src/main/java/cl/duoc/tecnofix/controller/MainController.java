package cl.duoc.tecnofix.controller;

import cl.duoc.tecnofix.dao.PersistenciaException;
import cl.duoc.tecnofix.model.Dispositivo;
import cl.duoc.tecnofix.model.EstadoDispositivo;
import cl.duoc.tecnofix.repository.TecnoFixRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MainController {

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltroEstado;
    @FXML private TableView<Dispositivo> tablaDispositivos;
    @FXML private TableColumn<Dispositivo, String> colCodigo;
    @FXML private TableColumn<Dispositivo, String> colTipo;
    @FXML private TableColumn<Dispositivo, String> colMarca;
    @FXML private TableColumn<Dispositivo, String> colModelo;
    @FXML private TableColumn<Dispositivo, String> colFalla;
    @FXML private TableColumn<Dispositivo, EstadoDispositivo> colEstado;
    @FXML private TableColumn<Dispositivo, Integer> colCosto;
    @FXML private TableColumn<Dispositivo, String> colRutCliente;
    @FXML private Label lblResumen;

    private final TecnoFixRepository repository = new TecnoFixRepository();
    private final ObservableList<Dispositivo> listaMaster = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colFalla.setCellValueFactory(new PropertyValueFactory<>("falla"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costoEstimado"));
        colRutCliente.setCellValueFactory(new PropertyValueFactory<>("rutCliente"));

        cmbFiltroEstado.setItems(FXCollections.observableArrayList(
                "TODOS", "INGRESADO", "EN_DIAGNOSTICO", "EN_REPARACION", "LISTO"
        ));
        cmbFiltroEstado.setValue("TODOS");

        configurarColoresFilas();
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        cmbFiltroEstado.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());

        cargarDatos();
    }

    private void configurarColoresFilas() {
        tablaDispositivos.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(Dispositivo item, boolean empty) {
                super.updateItem(item, empty);
                getStyleClass().removeAll("estado-ingresado", "estado-diagnostico", "estado-reparacion", "estado-listo");
                if (item != null && !empty && item.getEstado() != null) {
                    switch (item.getEstado()) {
                        case INGRESADO -> getStyleClass().add("estado-ingresado");
                        case EN_DIAGNOSTICO -> getStyleClass().add("estado-diagnostico");
                        case EN_REPARACION -> getStyleClass().add("estado-reparacion");
                        case LISTO -> getStyleClass().add("estado-listo");
                    }
                }
            }
        });
    }

    private void cargarDatos() {
        try {
            List<Dispositivo> dispositivos = repository.listarDispositivos();
            listaMaster.setAll(dispositivos);
            aplicarFiltros();
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    private void aplicarFiltros() {
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();
        String estadoFiltro = cmbFiltroEstado.getValue();

        List<Dispositivo> filtrados = listaMaster.stream()
                .filter(d -> {
                    boolean coincideTexto = texto.isEmpty()
                            || d.getCodigo().toLowerCase().contains(texto)
                            || d.getMarca().toLowerCase().contains(texto)
                            || d.getModelo().toLowerCase().contains(texto)
                            || d.getRutCliente().toLowerCase().contains(texto);
                    boolean coincideEstado = estadoFiltro == null || "TODOS".equals(estadoFiltro)
                            || d.getEstado().name().equals(estadoFiltro);
                    return coincideTexto && coincideEstado;
                })
                .collect(Collectors.toList());

        tablaDispositivos.setItems(FXCollections.observableArrayList(filtrados));
        lblResumen.setText("Total equipos mostrados: " + filtrados.size());
    }

    @FXML
    private void onNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditar() {
        Dispositivo seleccionado = tablaDispositivos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un dispositivo de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void onEliminar() {
        Dispositivo seleccionado = tablaDispositivos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un dispositivo de la tabla para eliminar.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText("¿Eliminar dispositivo " + seleccionado.getCodigo() + "?");
        confirm.setContentText(seleccionado.getMarca() + " " + seleccionado.getModelo());

        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            try {
                repository.eliminarDispositivo(seleccionado.getCodigo());
                cargarDatos();
            } catch (PersistenciaException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    @FXML
    private void onVerDiagnostico() {
        Dispositivo seleccionado = tablaDispositivos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un dispositivo para ver su diagnóstico.");
            return;
        }
        String detalle = seleccionado.generarResumenDiagnostico()
                + "\nEstado: " + seleccionado.getEstado()
                + "\nCosto estimado: $" + seleccionado.getCostoEstimado()
                + "\nDetalle extra: " + (seleccionado.getDetalleExtra() != null ? seleccionado.getDetalleExtra() : "N/A");
        mostrarAlerta(Alert.AlertType.INFORMATION, "Resumen de Diagnóstico", detalle);
    }

    @FXML
    private void onActualizar() {
        cargarDatos();
    }

    private void abrirFormulario(Dispositivo dispositivo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/tecnofix/view/formulario-view.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();
            controller.inicializar(repository, dispositivo);

            Stage stage = new Stage();
            stage.setTitle(dispositivo == null ? "Nuevo Dispositivo" : "Editar Dispositivo");
            stage.initModality(Modality.APPLICATION_MODAL);
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/cl/duoc/tecnofix/css/styles.css").toExternalForm());
            stage.setScene(scene);
            stage.showAndWait();

            if (controller.isGuardado()) {
                cargarDatos();
            }
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al abrir formulario", e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}