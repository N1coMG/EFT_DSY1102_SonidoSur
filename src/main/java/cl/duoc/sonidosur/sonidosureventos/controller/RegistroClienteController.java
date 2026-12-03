package cl.duoc.sonidosur.sonidosureventos.controller;

import cl.duoc.sonidosur.sonidosureventos.modelo.Cliente;
import cl.duoc.sonidosur.sonidosureventos.repository.ClienteRepository;
import cl.duoc.sonidosur.sonidosureventos.repository.EquipoRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Map;

public class RegistroClienteController {
    @FXML private MenuButton menuNavegacion;
    @FXML private ComboBox<String> cmbTipoCliente;
    @FXML private TextField txtRutCliente;
    @FXML private TextField txtDVCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtApellidoCliente;
    @FXML private TextField txtCelularCliente;
    @FXML private TextField txtEmailCliente;
    @FXML private TableView<Cliente> tablaClientes;
    @FXML private TableColumn<Cliente, Number> colIdCliente;
    @FXML private TableColumn<Cliente, Number> colArriendosCliente;
    @FXML private TableColumn<Cliente, String> colNombreCliente;
    @FXML private TableColumn<Cliente, String> colTipoCliente;
    @FXML private TableColumn<Cliente, String> colCelularCliente;
    @FXML private TableColumn<Cliente, String> colCorreoCliente;
    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelarEdicion;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;
    @FXML private Button btnGuardarCambios;

    private final ClienteRepository repo = new ClienteRepository();

    private final EquipoRepository equipoRepo = new EquipoRepository();
    private Map<Integer, Long> arriendosPorCliente = Map.of();
    private Cliente enEdicion;

    private static final String RUTA_BASE = "/cl/duoc/sonidosur/sonidosureventos/";

    @FXML
    public void initialize() {
        // 1. Cargar opciones del ComboBox de Tipo Cliente
        cmbTipoCliente.getItems().setAll("PERSONA", "EMPRESA");

        MenuItem itemInicio = new MenuItem("Inicio");
        MenuItem itemClientes = new MenuItem("Registro Cliente");
        MenuItem itemArriendos = new MenuItem("Registro Arriendo");

        itemInicio.setOnAction(e -> cambiarEscena(RUTA_BASE + "inicio-view.fxml", "SonidoSur Eventos - Inicio"));
        itemClientes.setOnAction(e -> cambiarEscena(RUTA_BASE + "registroCliente-view.fxml", "SonidoSur Eventos - Registro Clientes"));
        itemArriendos.setOnAction(e -> cambiarEscena(RUTA_BASE + "registroArriendo-view.fxml", "SonidoSur Eventos - Registro Arriendo y Equipos"));

        menuNavegacion.getItems().setAll(itemInicio, itemClientes, itemArriendos);

        colIdCliente.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getIdCliente()));
        colArriendosCliente.setCellValueFactory(c ->
                new SimpleLongProperty(arriendosPorCliente.getOrDefault(c.getValue().getIdCliente(), 0L)));
        colNombreCliente.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getNombreCliente() + " " + c.getValue().getApellidoCliente()));
        colTipoCliente.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getTipoCliente()));
        colCelularCliente.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getCelularCliente()));
        colCorreoCliente.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getEmailCliente()));
        tablaClientes.setPlaceholder(new Label("No hay clientes para mostrar."));

        limpiarFormulario();
        cargarTabla();
    }

    private void cambiarEscena(String rutaFxml, String titulo) {
        URL recurso = getClass().getResource(rutaFxml);
        if (recurso == null) {
            throw new IllegalStateException("No se encontró el archivo FXML en: " + rutaFxml);
        }

        try {
            Parent root = new FXMLLoader(recurso).load();
            Stage stage = (Stage) menuNavegacion.getScene().getWindow();
            stage.setTitle(titulo);
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            throw new RuntimeException("Error al cambiar a la vista: " + rutaFxml, e);
        }
    }

    @FXML
    private void onRegistrarCliente() {
        guardarCliente(null);
    }

    @FXML
    private void onGuardarCambios() {
        if (enEdicion != null) {
            guardarCliente(enEdicion);
        }
    }

    private void guardarCliente(Cliente clienteOriginal) {
        if (!hayRepo()) {
            return;
        }

        Cliente cliente;
        try {
            cliente = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        String resultado;
        try {
            if (clienteOriginal == null) {
                if (!confirmarOperacion("Registrar cliente", "¿Deseas registrar a " + describir(cliente) + "?")) {
                    return;
                }
                repo.insertar(cliente);
                resultado = " registrado correctamente.";
            } else {
                cliente.setIdCliente(clienteOriginal.getIdCliente());
                repo.actualizar(cliente);
                resultado = " actualizado correctamente.";
            }
        } catch (SQLException e) {
            mostrarError("Error en base de datos: " + e.getMessage());
            return;
        }

        limpiarFormulario();
        cargarTabla();
        mostrarExito(describir(cliente) + resultado);
    }

    @FXML
    private void onEditarCliente(){
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un cliente de la tabla para editar.");
            return;
        }

        enEdicion = seleccionado;
        txtRutCliente.setText(String.valueOf(seleccionado.getRunCliente()));
        txtDVCliente.setText(seleccionado.getDvCliente());
        txtNombreCliente.setText(seleccionado.getNombreCliente());
        txtApellidoCliente.setText(seleccionado.getApellidoCliente());
        cmbTipoCliente.setValue(seleccionado.getTipoCliente());
        txtCelularCliente.setText(seleccionado.getCelularCliente());
        txtEmailCliente.setText(seleccionado.getEmailCliente());

        actualizarBotones();
        txtRutCliente.requestFocus();
        mostrarInfo("Editando " + describir(seleccionado) + ". Modifica los datos y presiona Guardar cambios.");
    }

    @FXML
    private void onCancelarEdicion() {
        limpiarFormulario();
        mostrarInfo("Edición cancelada.");
    }

    @FXML
    private void onEliminarCliente() {
        if (!hayRepo()) {
            return;
        }

        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un cliente de la tabla para eliminar.");
            return;
        }

        if (!confirmarOperacion("Eliminar cliente", "¿Deseas eliminar a " + describir(seleccionado) + "?\n\n"
                + "También se eliminarán todos los arriendos asociados a este cliente.")) {
            return;
        }

        try {
            repo.eliminar(seleccionado.getIdCliente());
        } catch (SQLException e) {
            mostrarError("Error en base de datos: " + e.getMessage());
            return;
        }

        cargarTabla();
        mostrarExito(describir(seleccionado) + " eliminado correctamente.");
    }

    private boolean hayRepo() {
        if (repo == null) {
            mostrarError("Aún no hay una instancia de ClienteRepository asignada en RegistroClienteController.");
            return false;
        }   
        return true;
    }

    private void cargarTabla() {
        if (!hayRepo()) {
            tablaClientes.getItems().clear();
            return;
        }
        try {
            arriendosPorCliente = equipoRepo.contarArriendosPorCliente();
            tablaClientes.setItems(FXCollections.observableArrayList(repo.obtenerTodo()));
        } catch (SQLException e) {
            tablaClientes.getItems().clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        }
    }

    private String describir(Cliente cliente) {
        return cliente.getNombreCliente() + " " + cliente.getApellidoCliente() + " (" + cliente.getRutFormateado() + ")";
    }

    private void mostrarExito(String mensaje) {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", mensaje);
    }

    private void mostrarInfo(String mensaje) {
        mostrarAlerta(Alert.AlertType.INFORMATION, "Información", mensaje);
    }

    private void mostrarError(String mensaje) {
        mostrarAlerta(Alert.AlertType.ERROR, "Error", mensaje);
    }

    private boolean confirmarOperacion(String titulo, String mensaje) {
        ButtonType si = new ButtonType("Sí", ButtonBar.ButtonData.YES);
        ButtonType no = new ButtonType("No", ButtonBar.ButtonData.NO);
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensaje, si, no);
        alerta.initOwner(tablaClientes.getScene().getWindow());
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        return alerta.showAndWait().orElse(no) == si;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void limpiarFormulario() {
        enEdicion = null;
        txtRutCliente.clear();
        txtDVCliente.clear();
        txtNombreCliente.clear();
        txtApellidoCliente.clear();
        cmbTipoCliente.setValue(null);
        txtCelularCliente.clear();
        txtEmailCliente.clear();
        actualizarBotones();
        tablaClientes.getSelectionModel().clearSelection();
    }

    private void actualizarBotones() {
        boolean editando = enEdicion != null;
        btnRegistrar.setVisible(!editando);
        btnRegistrar.setManaged(!editando);
        btnGuardarCambios.setVisible(editando);
        btnGuardarCambios.setManaged(editando);
        btnCancelarEdicion.setVisible(editando);
        btnCancelarEdicion.setManaged(editando);
        btnEditar.setDisable(editando);
        btnEliminar.setDisable(editando);
        tablaClientes.setDisable(editando);
    }

    private Cliente crearDesdeFormulario() {
        int run = leerRut(txtRutCliente.getText());
        String dv = txtDVCliente.getText();
        String nombre = txtNombreCliente.getText();
        String apellido = txtApellidoCliente.getText();
        String tipo = cmbTipoCliente.getValue();
        String celular = txtCelularCliente.getText() != null ? txtCelularCliente.getText().replaceAll("\\s+", "") : "";
        String email = txtEmailCliente.getText();

        return new Cliente(run, dv, nombre, apellido, email, tipo, celular);
    }

    private int leerRut(String texto) {
        String rut = texto == null ? "" : texto.trim();
        if (!rut.matches("[0-9]+")) {
            throw new IllegalArgumentException("El RUT debe contener solo números, sin puntos ni dígito verificador.");
        }
        if (rut.length() < 8) {
            throw new IllegalArgumentException("El RUT numérico debe tener al menos 8 dígitos.");
        }
        if (rut.length() > 8) {
            throw new IllegalArgumentException("El RUT numérico debe tener como máximo 8 dígitos.");
        }
        return Integer.parseInt(rut);
    }
}
