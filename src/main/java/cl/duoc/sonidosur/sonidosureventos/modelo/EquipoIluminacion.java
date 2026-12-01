package cl.duoc.sonidosur.sonidosureventos.modelo;

public class EquipoIluminacion extends EquipoAudiovisual implements OperableEnEvento {

    private static final String TIPO = "Equipo Iluminación";
    private static final int PRECIO_BASE = 20000;
    private int focos;
    private boolean usaDmx;
    private boolean requiereOperador;

    public EquipoIluminacion(int id, String codigo, int diasArriendo, int cantidad,
                             String estado, int idCliente, int focos, boolean usaDmx, boolean requiereOperador) {
        super(id, codigo, diasArriendo, cantidad, estado, idCliente);
        setFocos(focos);
        this.usaDmx = usaDmx;
        this.requiereOperador = requiereOperador;
    }

    public EquipoIluminacion(String codigo, int diasArriendo, int cantidad, String estado, int idCliente,
                             int focos, boolean usaDmx, boolean requiereOperador) {
        super(codigo, diasArriendo, cantidad, estado, idCliente);
        setFocos(focos);
        this.usaDmx = usaDmx;
        this.requiereOperador = requiereOperador;
    }

    public int getFocos() {
        return focos;
    }

    public void setFocos(int focos) {
        if (focos < 1 || focos > 20) {
            throw new IllegalArgumentException("Cantidad de focos debe estar entre 1 y 20");
        }
        this.focos = focos;
    }

    public boolean isUsaDmx() {
        return usaDmx;
    }

    public void setUsaDmx(boolean usaDmx) {
        this.usaDmx = usaDmx;
    }

    @Override
    public double calcularGama(){
        int puntaje = 0;

        if (focos <= 5) {
            puntaje += 10;
        } else if (focos <= 12) {
            puntaje += 25;
        } else {
            puntaje += 40;
        }

        if (usaDmx) {
            puntaje += 25;
        } else {
            puntaje += 5;
        }

        if (puntaje <= 30) {
            return 1.0;
        } else if (puntaje <= 49) {
            return 1.15;
        } else {
            return 1.30;
        }
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    public boolean isRequiereOperador() {
        return requiereOperador;
    }

    public void setRequiereOperador(boolean requiereOperador) {
        this.requiereOperador = requiereOperador;
    }

    @Override
    public boolean requiereOperador() {
        return requiereOperador;
    }

    @Override
    public void activarOperador() {this.requiereOperador = true;}

    @Override
    public double calcularCostoArriendo() {
        double total = (PRECIO_BASE * getDiasArriendo() * getCantidad()) * calcularGama();

        if (requiereOperador) {
            total += 15000 * getDiasArriendo();
        }
        return total;
    }
}
