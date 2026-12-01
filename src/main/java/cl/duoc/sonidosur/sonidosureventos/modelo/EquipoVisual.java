package cl.duoc.sonidosur.sonidosureventos.modelo;

import java.util.List;

public class EquipoVisual extends EquipoAudiovisual {

    private static final List<String> cablesPermitidos = List.of("HDMI", "DP", "VGA");

    private static final String tipo = "Equipo Audiovisual";
    private static final int precioBase = 25000;
    private double pulgadas;
    private String tipoCable;

    public EquipoVisual(int id, String codigo, int diasArriendo, int cantidad,
                        double pulgadas, String tipoCable, String estado) {
        super(id, codigo, diasArriendo, cantidad, estado);
        setPulgadas(pulgadas);
        setTipoCable(tipoCable);
    }

    public EquipoVisual(String codigo, int diasArriendo, int cantidad,
                        double pulgadas, String tipoCable, String estado) {
        super(codigo, diasArriendo, cantidad, estado);
        setPulgadas(pulgadas);
        setTipoCable(tipoCable);
        setEstado(estado);
    }

    public double getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(double pulgadas) {
        if (pulgadas < 30 || pulgadas > 150){
            throw new IllegalArgumentException("Las pulgadas deben estar entre 30 y 150.");
        }
        this.pulgadas = pulgadas;
    }

    public String getTipoCable() {
        return tipoCable;
    }

    public void setTipoCable(String tipoCable) {
        String arreglo = tipoCable.trim().toUpperCase();
        if (tipoCable == null || !cablesPermitidos.contains(arreglo)){
            throw new IllegalArgumentException("Tipo de cable debe ser HDMI, DP, VGA");
        }
        this.tipoCable = tipoCable;
    }

    @Override
    public double calcularGamma(){
        int puntaje = 0;
        if (pulgadas >= 30 && pulgadas <= 70) {
            puntaje += 10;
        } else if (pulgadas > 70 && pulgadas <= 110) {
            puntaje += 25;
        } else if (pulgadas > 110 && pulgadas <= 150) {
            puntaje += 40;
        }

        switch (tipoCable.toUpperCase()) {
            case "VGA":
                puntaje += 5;
                break;
            case "HDMI":
                puntaje += 15;
                break;
            case "DP":
                puntaje += 25;
                break;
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
        return tipo;
    }

    @Override
    public double calcularCostoArriendo() {
        return (precioBase * getDiasArriendo() * getCantidad()) * calcularGamma();
    }
}
