package cl.duoc.sonidosur.sonidosureventos.modelo;

import java.util.List;
import java.util.Locale;

public class Cliente {
    private static final List<String> TIPOS_PERMITIDOS = List.of("PERSONA", "EMPRESA");
    private static final List<String> DOMINIOS_PERMITIDOS = List.of(
            "@gmail.com",
            "@outlook.com",
            "@hotmail.com",
            "@yahoo.com",
            "@icloud.com"
    );

    private int idCliente;
    private int runCliente;
    private String dvCliente;
    private String nombreCliente;
    private String apellidoCliente;
    private String celularCliente;
    private String emailCliente;
    private String tipoCliente;

    public Cliente(int runCliente, String dvCliente, String nombreCliente, String apellidoCliente,
                   String emailCliente, String tipoCliente, String celularCliente) {
        setRunCliente(runCliente);
        setDvCliente(dvCliente);
        setNombreCliente(nombreCliente);
        validarNombrePersonal(this.nombreCliente, "El nombre");
        setApellidoCliente(apellidoCliente);
        validarNombrePersonal(this.apellidoCliente, "El apellido");
        setTipoCliente(tipoCliente);
        setCelularCliente(celularCliente);
        setEmailCliente(emailCliente);
        if (this.emailCliente.length() > 100) {
            throw new IllegalArgumentException("El correo electrónico admite hasta 100 caracteres.");
        }
        String usuarioCorreo = this.emailCliente.substring(0, this.emailCliente.indexOf('@'));
        if (!usuarioCorreo.matches("[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*")) {
            throw new IllegalArgumentException("El formato del correo electrónico no es válido.");
        }
    }

    public Cliente(int idCliente, int runCliente, String dvCliente, String nombreCliente,
                   String apellidoCliente, String emailCliente, String tipoCliente, String celularCliente) {
        setIdCliente(idCliente);
        setRunCliente(runCliente);
        setDvCliente(dvCliente);
        setNombreCliente(nombreCliente);
        setApellidoCliente(apellidoCliente);
        setEmailCliente(emailCliente);
        setTipoCliente(tipoCliente);
        setCelularCliente(celularCliente);
    }

    private static void validarNombrePersonal(String valor, String campo) {
        if (!valor.matches("\\p{L}\\p{M}*(?:[ '\\-’]?\\p{L}\\p{M}*)*")) {
            throw new IllegalArgumentException(campo + " solo admite letras, espacios, guiones y apóstrofos.");
        }
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        if (idCliente < 0) {
            throw new IllegalArgumentException("El ID del cliente no puede ser negativo.");
        }
        this.idCliente= idCliente;
    }

    public int getRunCliente() {
        return runCliente;
    }

    public void setRunCliente(int runCliente) {
        if (runCliente < 10_000_000) {
            throw new IllegalArgumentException("El RUT numérico debe tener al menos 8 dígitos.");
        }
        this.runCliente = runCliente;
    }

    public String getDvCliente() {
        return dvCliente;
    }

    public void setDvCliente(String dvCliente) {
        if (dvCliente == null || dvCliente.isBlank()) {
            throw new IllegalArgumentException("El dígito verificador no puede estar vacío.");
        }
        String dvLimpio = dvCliente.trim().toUpperCase();
        if (!dvLimpio.matches("^[0-9K]$")) {
            throw new IllegalArgumentException("El dígito verificador debe ser un solo carácter (0-9 o K).");
        }
        this.dvCliente = dvLimpio;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        String nombreLimpio = nombreCliente.trim();
        if (nombreLimpio.length() < 3 || nombreLimpio.length() > 25) {
            throw new IllegalArgumentException("El nombre debe tener entre 3 y 25 caracteres.");
        }
        this.nombreCliente = nombreLimpio;
    }

    public String getApellidoCliente() {
        return apellidoCliente;
    }

    public void setApellidoCliente(String apellidoCliente) {
        if (apellidoCliente == null || apellidoCliente.isBlank()) {
            throw new IllegalArgumentException("El apellido no puede estar vacío.");
        }
        String apellidoLimpio = apellidoCliente.trim();
        if (apellidoLimpio.length() < 3 || apellidoLimpio.length() > 25) {
            throw new IllegalArgumentException("El apellido debe tener entre 3 y 25 caracteres.");
        }
        this.apellidoCliente = apellidoLimpio;
    }

    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        if (celularCliente == null || celularCliente.isBlank()) {
            throw new IllegalArgumentException("El celular no puede estar vacío.");
        }
        String celularLimpio = celularCliente.trim();
        if (!celularLimpio.matches("^9\\d{8}$")) {
            throw new IllegalArgumentException("El celular debe tener 9 dígitos y comenzar con 9.");
        }
        this.celularCliente = celularLimpio;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        if (emailCliente == null || emailCliente.isBlank()) {
            throw new IllegalArgumentException("El correo electrónico no puede estar vacío.");
        }
        String correoLimpio = emailCliente.trim().toLowerCase();
        int arrobaIndex = correoLimpio.indexOf('@');

        if (arrobaIndex <= 0 || arrobaIndex != correoLimpio.lastIndexOf('@')) {
            throw new IllegalArgumentException("El formato del correo electrónico no es válido.");
        }

        boolean dominioValido = DOMINIOS_PERMITIDOS.stream().anyMatch(correoLimpio::endsWith);
        if (!dominioValido) {
            throw new IllegalArgumentException("El dominio del correo electrónico no está permitido.");
        }

        this.emailCliente = correoLimpio;
    }

    public String getRutFormateado() {
        return runCliente + "-" + dvCliente;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        if (tipoCliente == null || tipoCliente.isBlank()) {
            throw new IllegalArgumentException("Selecciona el tipo de cliente.");
        }
        String tipoCliLimpio = tipoCliente.trim().toUpperCase();
        if (!TIPOS_PERMITIDOS.contains(tipoCliLimpio)) {
            throw new IllegalArgumentException("Tipo de cliente debe ser PERSONA o EMPRESA");
        }
        this.tipoCliente = tipoCliLimpio;
    }
}
