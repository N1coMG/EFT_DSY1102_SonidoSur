package cl.duoc.sonidosur.sonidosureventos.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class RegistroClienteController {
    @FXML
    private MenuButton menuNavegacion;

    @FXML
    private ComboBox<String> cmbTipoCliente;

    private static final String RUTA_BASE = "/cl/duoc/sonidosur/sonidosureventos/";

    @FXML
    public void initialize() {
        // 1. Cargar opciones del ComboBox de Tipo Cliente
        cmbTipoCliente.getItems().setAll("PERSONA", "EMPRESA");

        // 2. Configurar opciones del menú hamburguesa
        MenuItem itemInicio = new MenuItem("Inicio");
        MenuItem itemClientes = new MenuItem("Registro Cliente");
        MenuItem itemArriendos = new MenuItem("Registro Arriendo");

        itemInicio.setOnAction(e -> cambiarEscena(RUTA_BASE + "inicio-view.fxml", "SonidoSur Eventos - Inicio"));
        itemClientes.setOnAction(e -> cambiarEscena(RUTA_BASE + "registroCliente-view.fxml", "SonidoSur Eventos - Registro Clientes"));
        itemArriendos.setOnAction(e -> cambiarEscena(RUTA_BASE + "registroArriendo-view.fxml", "SonidoSur Eventos - Registro Arriendo y Equipos"));

        menuNavegacion.getItems().setAll(itemInicio, itemClientes, itemArriendos);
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


}
