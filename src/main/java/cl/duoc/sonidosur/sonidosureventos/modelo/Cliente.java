package cl.duoc.sonidosur.sonidosureventos.modelo;

import java.util.List;

public class Cliente {
    private static final List<String> tiposPermitidos = List.of("Persona", "Empresa");

    private int runCliente;
    private String cvCliente;
    private String nombreCliente;
    private String tipoCliente;

    public Cliente(int runCliente, String cvCliente, String nombreCliente, String tipoCliente) {
        setRunCliente(runCliente);
        setCvCliente(cvCliente);
        setNombreCliente(nombreCliente);
        setTipoCliente(tipoCliente);
    }

    public int getRunCliente() {
        return runCliente;
    }

    public void setRunCliente(int runCliente) {
        this.runCliente = runCliente;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCvCliente() {
        return cvCliente;
    }

    public void setCvCliente(String cvCliente) {
        this.cvCliente = cvCliente;
    }
}
