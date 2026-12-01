package cl.duoc.sonidosur.sonidosureventos.modelo;

public interface OperableEnEvento {

    boolean requiereOperador();

    void activarOperador(boolean operador);
}
