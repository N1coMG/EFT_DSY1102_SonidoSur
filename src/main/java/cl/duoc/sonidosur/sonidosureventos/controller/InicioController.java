package cl.duoc.sonidosur.sonidosureventos.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class InicioController {
    private static final String RUTA_BASE = "/cl/duoc/sonidosur/sonidosureventos/";
    private static final String FXML_CLIENTES = RUTA_BASE + "registroCliente-view.fxml";
    private static final String FXML_EQUIPOS = RUTA_BASE + "registroArriendo-view.fxml";



    @FXML
    private void irRegistrarClientes(ActionEvent event) {
        cambiarEscena(event, FXML_CLIENTES, "SonidoSur Eventos - Registro Clientes");
    }

    @FXML
    private void irRegistrarArriendo(ActionEvent event) {
        cambiarEscena(event, FXML_EQUIPOS, "SonidoSur Eventos - Arriendos y Equipos");
    }

    private void cambiarEscena(ActionEvent event, String rutaFxml, String titulo) {
        URL recurso = getClass().getResource(rutaFxml);
        if (recurso == null) {
            throw new IllegalStateException("No se encontró el archivo FXML en la ruta: " + rutaFxml);
        }

        try {
            FXMLLoader loader = new FXMLLoader(recurso);
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            double ancho = stage.getWidth() > 0 ? stage.getWidth() : 1024;
            double alto = stage.getHeight() > 0 ? stage.getHeight() : 680;

            stage.setTitle(titulo);
            stage.setScene(new Scene(root, ancho, alto));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Error al cargar la vista: " + rutaFxml, e);
        }
    }
}
