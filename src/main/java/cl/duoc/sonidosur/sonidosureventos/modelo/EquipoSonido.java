package cl.duoc.sonidosur.sonidosureventos.modelo;

public class EquipoSonido extends EquipoAudiovisual implements OperableEnEvento {

    private static final String TIPO = "Equipo Sonido";
    private static final int PRECIO_BASE = 30000;
    private int watts;
    private int cantMicrofonos;
    private boolean requiereOperador;

    public EquipoSonido(int id, String codigo, int diasArriendo,
                        int cantidad, String estado, int idCliente, int watts, int cantMicrofonos, boolean requiereOperador) {
        super(id, codigo, diasArriendo, cantidad, estado, idCliente);
        setWatts(watts);
        setCantMicrofonos(cantMicrofonos);
        this.requiereOperador = requiereOperador;
    }

    public EquipoSonido(String codigo, int diasArriendo, int cantidad, String estado, int idCliente,
                        int watts, int cantMicrofonos, boolean requiereOperador) {
        super(codigo, diasArriendo, cantidad, estado, idCliente);
        setWatts(watts);
        setCantMicrofonos(cantMicrofonos);
        this.requiereOperador = requiereOperador;
    }

    public int getWatts() {
        return watts;
    }

    public void setWatts(int watts) {
        if (watts < 100 || watts > 2000) {
            throw new IllegalArgumentException("Watts deben ser entre 100 y 2000");
        }
        this.watts = watts;
    }

    public int getCantMicrofonos() {
        return cantMicrofonos;
    }

    public void setCantMicrofonos(int cantMicrofonos) {
        if (cantMicrofonos < 0 || cantMicrofonos > 10) {
            throw new IllegalArgumentException("Cantidad de microfonos debe estar entre 0 y 10");
        }
        this.cantMicrofonos = cantMicrofonos;
    }

    public boolean isRequiereOperador() {
        return requiereOperador;
    }

    public void setRequiereOperador(boolean requiereOperador) {
        this.requiereOperador = requiereOperador;
    }

    @Override
    public double calcularGama(){
        int puntaje = 0;

        if (watts <= 500) {
            puntaje += 10;
        } else if (watts <= 1200) {
            puntaje += 25;
        } else {
            puntaje += 40;
        }

        if (cantMicrofonos <= 2) {
            puntaje += 5;
        } else if (cantMicrofonos <= 6) {
            puntaje += 15;
        } else {
            puntaje += 25;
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

    @Override
    public boolean requiereOperador() {
        return requiereOperador;
    }

    @Override
    public void activarOperador() {this.requiereOperador = true;}

    @Override
    public double calcularCostoArriendo() {
        double total = (PRECIO_BASE * getDiasArriendo() * getCantidad()) * calcularGama();
        total += 2000 * cantMicrofonos;

        if (requiereOperador) {
            total += 15000 * getDiasArriendo();
        }

        return total;
    }

}