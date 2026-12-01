package cl.duoc.sonidosur.sonidosureventos.modelo;

import java.util.List;

public abstract class EquipoAudiovisual {

    private static final List<String> ESTADOS_VALIDOS = List.of("REGISTRADO", "ARRENDADO", "DEVUELTO");

    private int id;
    private String codigo;
    private int diasArriendo;
    private int cantidad;
    private String estado;
    private int idCliente;

    public EquipoAudiovisual(int id, String codigo, int diasArriendo, int cantidad, String estado, int idCliente) {
        setId(id);
        setCodigo(codigo);
        setDiasArriendo(diasArriendo);
        setCantidad(cantidad);
        setEstado(estado);
        setIdCliente(idCliente);
    }

    public EquipoAudiovisual(String codigo, int diasArriendo, int cantidad, String estado, int idCliente) {
        setCodigo(codigo);
        setDiasArriendo(diasArriendo);
        setCantidad(cantidad);
        setEstado(estado);
        setIdCliente(idCliente);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo.trim();
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public void setDiasArriendo(int diasArriendo) {
        if (diasArriendo < 1 || diasArriendo > 15){
            throw new IllegalArgumentException("Los dias de arriendo deben estar entre 1 y 15");
        }
        this.diasArriendo = diasArriendo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad < 1 || cantidad > 20) {
            throw new IllegalArgumentException("La cantidad debe estar entre 1 y 20");
        }
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        String arreglo = estado.trim().toUpperCase();
        if (arreglo == null || arreglo.isBlank()){
            throw new IllegalArgumentException("Estado no puede estar vacio");
        }
        if (!ESTADOS_VALIDOS.contains(arreglo)) {
            throw new IllegalArgumentException("Estado debe ser REGISTRADO, ARRENDADO o DEVUELTO");
        }
        this.estado = arreglo;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        if (idCliente <= 0) {
            throw new IllegalArgumentException("El ID del cliente debe ser mayor que 0.");
        }
        this.idCliente = idCliente;
    }

    public abstract double calcularGama();

    public abstract String getTipo();

    public abstract double calcularCostoArriendo();
}
