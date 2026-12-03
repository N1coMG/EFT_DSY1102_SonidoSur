package cl.duoc.sonidosur.sonidosureventos.controller;

import cl.duoc.sonidosur.sonidosureventos.modelo.Cliente;
import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoAudiovisual;
import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoIluminacion;
import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoSonido;
import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoVisual;
import cl.duoc.sonidosur.sonidosureventos.repository.ClienteRepository;
import cl.duoc.sonidosur.sonidosureventos.repository.EquipoRepository;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.sql.SQLException;
import java.text.Collator;
import java.text.NumberFormat;
import java.util.Comparator;
import java.util.Locale;

public class RegistroArriendoController {
    private static final String RUTA_BASE = "/cl/duoc/sonidosur/sonidosureventos/";
    private static final String VISUAL = EquipoVisual.TIPO;
    private static final String SONIDO = EquipoSonido.TIPO;
    private static final String ILUMINACION = EquipoIluminacion.TIPO;

    @FXML private MenuButton menuNavegacion;
    @FXML private ComboBox<String> cmbTipoEquipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtDiasArriendo;
    @FXML private TextField txtCantidad;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private ComboBox<Cliente> cmbCliente;

    @FXML private GridPane camposVisual;
    @FXML private TextField txtPulgadas;
    @FXML private ComboBox<String> cmbTipoCable;
    @FXML private GridPane camposSonido;
    @FXML private TextField txtWatts;
    @FXML private TextField txtMicrofonos;
    @FXML private CheckBox chkOperadorSonido;
    @FXML private GridPane camposIluminacion;
    @FXML private TextField txtFocos;
    @FXML private CheckBox chkUsaDmx;
    @FXML private CheckBox chkOperadorIluminacion;

    @FXML private Button btnRegistrar;
    @FXML private Button btnGuardarCambios;
    @FXML private Button btnCancelarEdicion;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;
    @FXML private TableView<EquipoAudiovisual> tablaEquipos;
    @FXML private TableColumn<EquipoAudiovisual, String> colCodigo;
    @FXML private TableColumn<EquipoAudiovisual, String> colTipo;
    @FXML private TableColumn<EquipoAudiovisual, Number> colDias;
    @FXML private TableColumn<EquipoAudiovisual, Number> colCantidad;
    @FXML private TableColumn<EquipoAudiovisual, String> colEstado;
    @FXML private TableColumn<EquipoAudiovisual, Number> colCliente;
    @FXML private TableColumn<EquipoAudiovisual, Number> colCosto;

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");
    private final NumberFormat formatoCosto = NumberFormat.getCurrencyInstance(LOCALE_CL);
    private final ClienteRepository clientesRepo = new ClienteRepository();

    private final EquipoRepository repo = new EquipoRepository();
    private EquipoAudiovisual enEdicion;

    @FXML
    private void initialize() {
        cmbTipoEquipo.getItems().setAll(VISUAL, SONIDO, ILUMINACION);
        cmbEstado.getItems().setAll("REGISTRADO", "ARRENDADO", "DEVUELTO");
        cmbTipoCable.getItems().setAll("HDMI", "DP", "VGA");

        cmbCliente.setConverter(new StringConverter<Cliente>() {
            @Override
            public String toString(Cliente cliente) {
                return cliente == null ? "" : nombreCompleto(cliente) + " (" + cliente.getRutFormateado() + ")";
            }

            @Override
            public Cliente fromString(String texto) {
                return cmbCliente.getValue();
            }
        });

        colCosto.setCellValueFactory(c -> new SimpleDoubleProperty(c.getValue().calcularCostoArriendo()));
        colCosto.setCellFactory(columna -> new TableCell<EquipoAudiovisual, Number>() {
            @Override
            protected void updateItem(Number costo, boolean vacia) {
                super.updateItem(costo, vacia);
                setText(vacia || costo == null ? null : formatoCosto.format(costo));
            }
        });

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colDias.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getDiasArriendo()));
        colCantidad.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCantidad()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colCliente.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getIdCliente()));
        tablaEquipos.setPlaceholder(new Label("No hay equipos para mostrar."));

        limpiarFormulario();
        cargarClientes();
        cargarTabla();
    }

    @FXML
    private void onIrInicio() {
        cambiarEscena("inicio-view.fxml", "SonidoSur Eventos");
    }

    @FXML
    private void onIrClientes() {
        cambiarEscena("registroCliente-view.fxml", "SonidoSur Eventos - Registro Clientes");
    }

    private void cambiarEscena(String vista, String titulo) {
        try {
            Parent contenido = FXMLLoader.load(getClass().getResource(RUTA_BASE + vista));
            Stage stage = (Stage) menuNavegacion.getScene().getWindow();
            stage.setTitle(titulo);
            stage.getScene().setRoot(contenido);
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir la vista: " + e.getMessage());
        }
    }

    @FXML
    private void onCambiarTipo() {
        String tipo = cmbTipoEquipo.getValue();
        mostrarNodo(camposVisual, VISUAL.equals(tipo));
        mostrarNodo(camposSonido, SONIDO.equals(tipo));
        mostrarNodo(camposIluminacion, ILUMINACION.equals(tipo));
    }

    @FXML
    private void onRegistrarEquipo() {
        guardarEquipo(null);
    }

    @FXML
    private void onGuardarCambios() {
        if (enEdicion != null) {
            guardarEquipo(enEdicion);
        }
    }

    private void guardarEquipo(EquipoAudiovisual original) {
        EquipoAudiovisual equipo;
        try {
            equipo = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Datos del equipo", e.getMessage());
            return;
        }

        if (original == null && !confirmar("Registrar equipo", "¿Deseas registrar el equipo " + describir(equipo) + "?")) {
            return;
        }

        try {
            if (original == null) {
                repo.insertar(equipo);
            } else {
                equipo.setId(original.getId());
                repo.actualizar(equipo);
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error en base de datos", e.getMessage());
            return;
        }

        limpiarFormulario();
        cargarTabla();
        String resultado = original == null ? " registrado correctamente." : " actualizado correctamente.";
        mostrarAlerta(Alert.AlertType.INFORMATION, "Equipo guardado", describir(equipo) + resultado);
    }

    @FXML
    private void onEditarEquipo() {
        EquipoAudiovisual equipo = tablaEquipos.getSelectionModel().getSelectedItem();
        if (equipo == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "Editar equipo", "Selecciona un equipo de la tabla para editar.");
            return;
        }

        enEdicion = equipo;
        cmbTipoEquipo.setValue(equipo.getTipo());
        txtCodigo.setText(equipo.getCodigo());
        txtDiasArriendo.setText(Integer.toString(equipo.getDiasArriendo()));
        txtCantidad.setText(Integer.toString(equipo.getCantidad()));
        cmbEstado.setValue(equipo.getEstado());
        Cliente cliente = cmbCliente.getItems().stream()
                .filter(registrado -> registrado.getIdCliente() == equipo.getIdCliente())
                .findFirst().orElse(null);
        cmbCliente.setValue(cliente);

        if (equipo instanceof EquipoVisual visual) {
            txtPulgadas.setText(Double.toString(visual.getPulgadas()));
            cmbTipoCable.setValue(visual.getTipoCable());
        } else if (equipo instanceof EquipoSonido sonido) {
            txtWatts.setText(Integer.toString(sonido.getWatts()));
            txtMicrofonos.setText(Integer.toString(sonido.getCantMicrofonos()));
            chkOperadorSonido.setSelected(sonido.isRequiereOperador());
        } else if (equipo instanceof EquipoIluminacion iluminacion) {
            txtFocos.setText(Integer.toString(iluminacion.getFocos()));
            chkUsaDmx.setSelected(iluminacion.isUsaDmx());
            chkOperadorIluminacion.setSelected(iluminacion.isRequiereOperador());
        }

        onCambiarTipo();
        actualizarBotones();
        txtCodigo.requestFocus();
    }

    @FXML
    private void onCancelarEdicion() {
        limpiarFormulario();
    }

    @FXML
    private void onEliminarEquipo() {
        EquipoAudiovisual equipo = tablaEquipos.getSelectionModel().getSelectedItem();
        if (equipo == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "Eliminar equipo", "Selecciona un equipo de la tabla para eliminar.");
            return;
        }
        if (!confirmar("Eliminar equipo", "¿Deseas eliminar el equipo " + describir(equipo) + "?")) {
            return;
        }

        try {
            repo.eliminar(equipo.getId());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error en base de datos", e.getMessage());
            return;
        }

        cargarTabla();
        mostrarAlerta(Alert.AlertType.INFORMATION, "Equipo eliminado", describir(equipo) + " eliminado correctamente.");
    }

    private EquipoAudiovisual crearDesdeFormulario() {
        String tipo = cmbTipoEquipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo de equipo.");
        }
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty() || codigo.length() > 80) {
            throw new IllegalArgumentException("El código debe tener entre 1 y 80 caracteres.");
        }
        int dias = leerEntero(txtDiasArriendo, "Días de arriendo", 1, 15);
        int cantidad = leerEntero(txtCantidad, "Cantidad", 1, 20);
        String estado = cmbEstado.getValue();
        if (estado == null) {
            throw new IllegalArgumentException("Selecciona el estado del equipo.");
        }
        Cliente cliente = cmbCliente.getValue();
        if (cliente == null) {
            throw new IllegalArgumentException("Selecciona un cliente registrado.");
        }
        int idCliente = cliente.getIdCliente();

        return switch (tipo) {
            case VISUAL -> new EquipoVisual(codigo, dias, cantidad, leerPulgadas(),
                    cmbTipoCable.getValue(), estado, idCliente);
            case SONIDO -> new EquipoSonido(codigo, dias, cantidad, estado, idCliente,
                    leerEntero(txtWatts, "Potencia", 100, 2000), leerEntero(txtMicrofonos, "Cantidad de micrófonos", 0, 10),
                    chkOperadorSonido.isSelected());
            case ILUMINACION -> new EquipoIluminacion(codigo, dias, cantidad, estado, idCliente,
                    leerEntero(txtFocos, "Cantidad de focos", 1, 20), chkUsaDmx.isSelected(),
                    chkOperadorIluminacion.isSelected());
            default -> throw new IllegalArgumentException("El tipo de equipo no es válido.");
        };
    }

    private int leerEntero(TextField campo, String nombre, int minimo, int maximo) {
        int valor;
        try {
            valor = Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nombre + ": ingresa un número entero.");
        }
        if (valor < minimo || valor > maximo) {
            throw new IllegalArgumentException(nombre + ": ingresa un valor entre " + minimo + " y " + maximo + ".");
        }
        return valor;
    }


    private double leerPulgadas() {
        String valor = txtPulgadas.getText().trim().replace(',', '.');
        if (!valor.matches("[0-9]+(?:\\.[0-9]{1,2})?")) {
            throw new IllegalArgumentException("Ingresa las pulgadas con hasta dos decimales.");
        }
        double pulgadas = Double.parseDouble(valor);
        if (pulgadas < 30 || pulgadas > 150) {
            throw new IllegalArgumentException("Las pulgadas deben estar entre 30 y 150.");
        }
        return pulgadas;
    }

    private void cargarClientes() {
        try {
            cmbCliente.getItems().setAll(clientesRepo.obtenerTodo().stream()
                    .sorted(Comparator.comparing(this::nombreCompleto, Collator.getInstance(LOCALE_CL)))
                    .toList());
            if (cmbCliente.getItems().isEmpty()) {
                cmbCliente.setPromptText("Sin clientes registrados");
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cargar clientes", e.getMessage());
        }
    }

    private String nombreCompleto(Cliente cliente) {
        return cliente.getNombreCliente() + " " + cliente.getApellidoCliente();
    }

    private void cargarTabla() {
        try {
            tablaEquipos.getItems().setAll(repo.obtenerTodo());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cargar equipos", e.getMessage());
        }
    }

    private void limpiarFormulario() {
        enEdicion = null;
        cmbTipoEquipo.setValue(null);
        txtCodigo.clear();
        txtDiasArriendo.clear();
        txtCantidad.clear();
        cmbEstado.setValue(null);
        cmbCliente.setValue(null);
        txtPulgadas.clear();
        cmbTipoCable.setValue(null);
        txtWatts.clear();
        txtMicrofonos.clear();
        chkOperadorSonido.setSelected(false);
        txtFocos.clear();
        chkUsaDmx.setSelected(false);
        chkOperadorIluminacion.setSelected(false);
        tablaEquipos.getSelectionModel().clearSelection();
        onCambiarTipo();
        actualizarBotones();
    }

    private void actualizarBotones() {
        boolean editando = enEdicion != null;
        mostrarNodo(btnRegistrar, !editando);
        mostrarNodo(btnGuardarCambios, editando);
        mostrarNodo(btnCancelarEdicion, editando);
        btnEditar.setDisable(editando);
        btnEliminar.setDisable(editando);
        tablaEquipos.setDisable(editando);
    }

    private void mostrarNodo(javafx.scene.Node nodo, boolean mostrar) {
        nodo.setVisible(mostrar);
        nodo.setManaged(mostrar);
    }

    private String describir(EquipoAudiovisual equipo) {
        return equipo.getCodigo() + " (" + equipo.getTipo() + ")";
    }

    private boolean confirmar(String titulo, String mensaje) {
        ButtonType si = new ButtonType("Sí", ButtonBar.ButtonData.YES);
        ButtonType no = new ButtonType("No", ButtonBar.ButtonData.NO);
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensaje, si, no);
        configurarAlerta(alerta, titulo);
        return alerta.showAndWait().orElse(no) == si;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        configurarAlerta(alerta, titulo);
        alerta.showAndWait();
    }

    private void configurarAlerta(Alert alerta, String titulo) {
        if (menuNavegacion.getScene() != null) {
            alerta.initOwner(menuNavegacion.getScene().getWindow());
        }
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
    }
}
