package cl.duoc.tecnofix.controller;

import cl.duoc.tecnofix.dao.PersistenciaException;
import cl.duoc.tecnofix.model.*;
import cl.duoc.tecnofix.repository.TecnoFixRepository;
import cl.duoc.tecnofix.util.Validador;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FormularioController {

    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtFalla;
    @FXML private ComboBox<EstadoDispositivo> cmbEstado;
    @FXML private TextField txtCosto;
    @FXML private TextField txtDetalleExtra;

    @FXML private TextField txtRutCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtTelefonoCliente;
    @FXML private TextField txtCorreoCliente;

    private TecnoFixRepository repository;
    private Dispositivo dispositivoEditar;
    private boolean guardado = false;

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("NOTEBOOK", "SMARTPHONE", "CONSOLA"));
        cmbTipo.setValue("NOTEBOOK");
        cmbEstado.setItems(FXCollections.observableArrayList(EstadoDispositivo.values()));
        cmbEstado.setValue(EstadoDispositivo.INGRESADO);
    }

    public void inicializar(TecnoFixRepository repository, Dispositivo dispositivo) {
        this.repository = repository;
        this.dispositivoEditar = dispositivo;

        if (dispositivo != null) {
            txtCodigo.setText(dispositivo.getCodigo());
            txtCodigo.setDisable(true);
            cmbTipo.setValue(dispositivo.getTipo());
            txtMarca.setText(dispositivo.getMarca());
            txtModelo.setText(dispositivo.getModelo());
            txtFalla.setText(dispositivo.getFalla());
            cmbEstado.setValue(dispositivo.getEstado());
            txtCosto.setText(String.valueOf(dispositivo.getCostoEstimado()));
            txtDetalleExtra.setText(dispositivo.getDetalleExtra());
            txtRutCliente.setText(dispositivo.getRutCliente());

            try {
                Cliente c = repository.buscarCliente(dispositivo.getRutCliente());
                if (c != null) {
                    txtNombreCliente.setText(c.getNombre());
                    txtTelefonoCliente.setText(c.getTelefono());
                    txtCorreoCliente.setText(c.getCorreo());
                }
            } catch (PersistenciaException ignored) {
            }
        }
    }

    public boolean isGuardado() {
        return guardado;
    }

    @FXML
    private void onGuardar() {
        String codigo = txtCodigo.getText().trim();
        String tipo = cmbTipo.getValue();
        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String falla = txtFalla.getText().trim();
        EstadoDispositivo estado = cmbEstado.getValue();
        String detalle = txtDetalleExtra.getText().trim();

        String rut = txtRutCliente.getText().trim();
        String nombre = txtNombreCliente.getText().trim();
        String telefono = txtTelefonoCliente.getText().trim();
        String correo = txtCorreoCliente.getText().trim();

        if (!Validador.noVacio(codigo) || !Validador.noVacio(marca) || !Validador.noVacio(modelo) || !Validador.noVacio(falla)) {
            mostrarError("Completa código, marca, modelo y falla del dispositivo.");
            return;
        }
        if (!Validador.esRutValido(rut) || !Validador.noVacio(nombre) || !Validador.noVacio(telefono) || !Validador.esCorreoValido(correo)) {
            mostrarError("Verifica los datos del cliente (RUT con guión ej. 11.111.111-1, nombre, teléfono y correo válido).");
            return;
        }

        int costo;
        try {
            costo = Integer.parseInt(txtCosto.getText().trim());
            if (!Validador.esCostoValido(costo)) {
                mostrarError("El costo debe ser un número mayor o igual a 0.");
                return;
            }
        } catch (NumberFormatException e) {
            mostrarError("El costo estimado debe ser un número entero.");
            return;
        }

        try {
            Cliente cliente = new Cliente(rut, nombre, telefono, correo);
            repository.guardarCliente(cliente);

            Dispositivo dispositivo = switch (tipo) {
                case "SMARTPHONE" -> new Smartphone(codigo, marca, modelo, falla, estado, costo, detalle, rut);
                case "CONSOLA" -> new Consola(codigo, marca, modelo, falla, estado, costo, detalle, rut);
                default -> new Notebook(codigo, marca, modelo, falla, estado, costo, detalle, rut);
            };

            if (dispositivoEditar == null) {
                repository.guardarDispositivo(dispositivo);
            } else {
                repository.actualizarDispositivo(dispositivo);
            }

            guardado = true;
            cerrarVentana();
        } catch (PersistenciaException e) {
            mostrarError("Error al guardar en MySQL: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}