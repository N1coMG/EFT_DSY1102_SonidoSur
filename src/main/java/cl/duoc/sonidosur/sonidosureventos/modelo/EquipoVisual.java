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

    }

    @Override
    public String getTipo() {
        return tipo;
    }

    @Override
    public double calcularCostoArriendo() {

    }
}
