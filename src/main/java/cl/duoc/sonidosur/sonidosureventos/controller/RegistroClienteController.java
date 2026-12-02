package cl.duoc.sonidosur.sonidosureventos.controller;

import cl.duoc.sonidosur.sonidosureventos.modelo.Cliente;
import cl.duoc.sonidosur.sonidosureventos.repository.ClienteRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;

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
    @FXML private TableColumn<Cliente, String> colNombreCliente;
    @FXML private TableColumn<Cliente, String> colTipoCliente;
    @FXML private TableColumn<Cliente, String> colCelularCliente;
    @FXML private TableColumn<Cliente, String> colCorreoCliente;
    @FXML private Button btnRegistrar;

    private final ClienteRepository repo = new ClienteRepository();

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
            double ancho = stage.getWidth() > 0 ? stage.getWidth() : 1024;
            double alto = stage.getHeight() > 0 ? stage.getHeight() : 680;

            stage.setTitle(titulo);
            stage.setScene(new Scene(root, ancho, alto));
        } catch (IOException e) {
            throw new RuntimeException("Error al cambiar a la vista: " + rutaFxml, e);
        }
    }

    @FXML
    private void onRegistrarCliente(){

    }

    @FXML
    private void onEditarCliente(){

    }

    @FXML
    private void onEliminarCliente(){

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
        if (btnRegistrar != null) {
            btnRegistrar.setText("Registrar");
        }
        tablaClientes.getSelectionModel().clearSelection();
    }

    private Cliente crearDesdeFormulario() {
        int run = leerEntero(txtRutCliente.getText(), "RUT: debe ser un número entero sin dígito verificador.");
        String dv = txtDVCliente.getText();
        String nombre = txtNombreCliente.getText();
        String apellido = txtApellidoCliente.getText();
        String tipo = cmbTipoCliente.getValue();
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Selecciona el tipo de cliente.");
        }
        String celular = txtCelularCliente.getText() != null ? txtCelularCliente.getText().replaceAll("\\s+", "") : "";
        String email = txtEmailCliente.getText();

        return new Cliente(run, dv, nombre, apellido, email, tipo, celular);
    }

    private int leerEntero(String texto, String mensajeError) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(mensajeError);
        }
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }


}
