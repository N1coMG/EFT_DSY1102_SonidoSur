package cl.duoc.sonidosur.sonidosureventos.modelo;

public class EquipoIluminacion extends EquipoAudiovisual implements OperableEnEvento {


    @Override
    public String getTipo() {
        return "";
    }

    @Override
    public double calcularCostoArriendo() {
        return 0;
    }

    @Override
    public boolean requiereOperador() {
        return false;
    }

    @Override
    public void activarOperador(boolean operador) {

    }
}
