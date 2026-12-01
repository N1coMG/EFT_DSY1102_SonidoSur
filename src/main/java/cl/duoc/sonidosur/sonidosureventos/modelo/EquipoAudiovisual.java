package cl.duoc.sonidosur.sonidosureventos.modelo;

public abstract class EquipoAudiovisual {

    private int id;
    private String codigo;
    private int diasArriendo;
    private int cantidad;

    public EquipoAudiovisual(int id, String codigo, int diasArriendo, int cantidad) {
        setId(id);
        setCodigo(codigo);
        setDiasArriendo(diasArriendo);
        setCantidad(cantidad);
    }

    public EquipoAudiovisual(String codigo, int diasArriendo, int cantidad) {
        setCodigo(codigo);
        setDiasArriendo(diasArriendo);
        setCantidad(cantidad);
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

    public abstract String getTipo();

    public abstract double calcularCostoArriendo();
}
