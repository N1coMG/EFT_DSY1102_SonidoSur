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
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public void setDiasArriendo(int diasArriendo) {
        this.diasArriendo = diasArriendo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
