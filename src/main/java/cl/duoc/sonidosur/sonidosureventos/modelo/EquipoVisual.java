package cl.duoc.sonidosur.sonidosureventos.modelo;

import java.util.List;

public class EquipoVisual extends EquipoAudiovisual {

    private static final List<String> CABLES_PERMITIDOS = List.of("HDMI", "DP", "VGA");

    private static final String TIPO = "Equipo Visual";
    private static final int PRECIO_BASE = 25000;
    private double pulgadas;
    private String tipoCable;

    public EquipoVisual(int id, String codigo, int diasArriendo, int cantidad,
                        double pulgadas, String tipoCable, String estado, int idCliente) {
        super(id, codigo, diasArriendo, cantidad, estado, idCliente);
        setPulgadas(pulgadas);
        setTipoCable(tipoCable);
    }

    public EquipoVisual(String codigo, int diasArriendo, int cantidad,
                        double pulgadas, String tipoCable, String estado, int idCliente) {
        super(codigo, diasArriendo, cantidad, estado, idCliente);
        setPulgadas(pulgadas);
        setTipoCable(tipoCable);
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
        if (tipoCable == null || tipoCable.isBlank()){
            throw new IllegalArgumentException("El tipo de cable no puede estar vacio");
        }
        String arreglo = tipoCable.trim().toUpperCase();
        if (!CABLES_PERMITIDOS.contains(arreglo)){
            throw new IllegalArgumentException("Tipo de cable debe ser HDMI, DP, VGA");
        }
        this.tipoCable = arreglo;
    }

    @Override
    public double calcularGama(){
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
        return TIPO;
    }

    @Override
    public double calcularCostoArriendo() {
        return (PRECIO_BASE * getDiasArriendo() * getCantidad()) * calcularGama();
    }
}
