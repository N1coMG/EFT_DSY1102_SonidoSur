package cl.duoc.sonidosur.sonidosureventos.repository;

import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoAudiovisual;
import java.sql.SQLException;
import java.util.List;

public class EquipoRepository extends RepositorioBase<EquipoAudiovisual> {

    @Override
    public List<EquipoAudiovisual> obtenerTodo() throws SQLException {
        return List.of();
    }

    @Override
    public void insertar(EquipoAudiovisual equipo) throws SQLException {

    }

    @Override
    public void actualizar(EquipoAudiovisual equipo) throws SQLException {

    }

    @Override
    public void eliminar(int id) throws SQLException {

    }

    private String mapearEstado(int idEstado) throws SQLException {
        if (idEstado == 1) {
            return "REGISTRADO";
        } else if (idEstado == 2) {
            return "ARRENDADO";
        } else if (idEstado == 3) {
            return "DEVUELTO";
        } else {
            throw new SQLException("Estado desconocido en BD: " + idEstado);
        }
    }

    private int mapearIdEstado(String estado) {
        if ("REGISTRADO".equalsIgnoreCase(estado)) {
            return 1;
        } else if ("ARRENDADO".equalsIgnoreCase(estado)) {
            return 2;
        } else if ("DEVUELTO".equalsIgnoreCase(estado)) {
            return 3;
        } else {
            throw new IllegalArgumentException("Estado no válido: " + estado);
        }
    }

    private String mapearTipoCable(int idTipoCable) throws SQLException {
        if (idTipoCable == 1) {
            return "HDMI";
        } else if (idTipoCable == 2) {
            return "DP";
        } else if (idTipoCable == 3) {
            return "VGA";
        } else {
            throw new SQLException("Tipo de cable desconocido en BD: " + idTipoCable);
        }
    }

    private int mapearIdTipoCable(String tipoCable) {
        if ("HDMI".equalsIgnoreCase(tipoCable)) {
            return 1;
        } else if ("DP".equalsIgnoreCase(tipoCable)) {
            return 2;
        } else if ("VGA".equalsIgnoreCase(tipoCable)) {
            return 3;
        } else {
            throw new IllegalArgumentException("Tipo de cable no válido: " + tipoCable);
        }
    }
}
