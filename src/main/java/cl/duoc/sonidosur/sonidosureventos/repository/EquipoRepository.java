package cl.duoc.sonidosur.sonidosureventos.repository;

import cl.duoc.sonidosur.sonidosureventos.conexion.ConexionBD;
import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoAudiovisual;
import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoIluminacion;
import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoSonido;
import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoVisual;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EquipoRepository extends RepositorioBase<EquipoAudiovisual> {

    public Map<Integer, Long> contarArriendosPorCliente() throws SQLException {
        Map<Integer, Long> cantidades = new HashMap<>();
        String sql = "SELECT id_cliente, COUNT(*) AS total FROM equipo GROUP BY id_cliente";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                cantidades.put(resultado.getInt("id_cliente"), resultado.getLong("total"));
            }
        }
        return cantidades;
    }

    @Override
    public List<EquipoAudiovisual> obtenerTodo() throws SQLException {
        List<EquipoAudiovisual> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipo";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                int id = resultado.getInt("id");
                int idCliente = resultado.getInt("id_cliente");
                int idTipoEquipo = resultado.getInt("id_tipo_equipo");
                int idEstado = resultado.getInt("id_estado");
                String codigo = resultado.getString("codigo");
                int diasArriendo = resultado.getInt("dias_arriendo");
                int cantidad = resultado.getInt("cantidad");
                String estado = mapearEstado(idEstado);

                if (idTipoEquipo == 1) {
                    double pulgadas = resultado.getDouble("pulgadas");
                    int idTipoCable = resultado.getInt("id_tipo_cable");
                    String tipoCable = mapearTipoCable(idTipoCable);

                    EquipoVisual equipo = new EquipoVisual(
                            id, codigo, diasArriendo, cantidad,
                            pulgadas, tipoCable, estado, idCliente
                    );
                    lista.add(equipo);

                } else if (idTipoEquipo == 2) {
                    int watts = resultado.getInt("watts");
                    int cantMicrofonos = resultado.getInt("cant_microfonos");
                    boolean requiereOperador = resultado.getBoolean("requiere_operador");

                    EquipoSonido equipo = new EquipoSonido(
                            id, codigo, diasArriendo, cantidad,
                            estado, idCliente, watts, cantMicrofonos, requiereOperador
                    );
                    lista.add(equipo);

                } else if (idTipoEquipo == 3) {
                    int focos = resultado.getInt("focos");
                    boolean usaDmx = resultado.getBoolean("usa_dmx");
                    boolean requiereOperador = resultado.getBoolean("requiere_operador");

                    EquipoIluminacion equipo = new EquipoIluminacion(
                            id, codigo, diasArriendo, cantidad,
                            estado, idCliente, focos, usaDmx, requiereOperador
                    );
                    lista.add(equipo);

                } else {
                    throw new SQLException("Tipo de equipo desconocido en BD: " + idTipoEquipo);
                }
            }
        }
        return lista;
    }

    @Override
    public void insertar(EquipoAudiovisual equipo) throws SQLException {
        String sql = "INSERT INTO equipo (id_cliente, id_tipo_equipo, id_estado, codigo, " +
                "dias_arriendo, cantidad, pulgadas, id_tipo_cable, watts, " +
                "cant_microfonos, focos, usa_dmx, requiere_operador) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)) {

            sentencia.setInt(1, equipo.getIdCliente());
            sentencia.setInt(3, mapearIdEstado(equipo.getEstado()));
            sentencia.setString(4, equipo.getCodigo());
            sentencia.setInt(5, equipo.getDiasArriendo());
            sentencia.setInt(6, equipo.getCantidad());

            if (equipo instanceof EquipoVisual) {
                EquipoVisual visual = (EquipoVisual) equipo;

                sentencia.setInt(2, 1);
                sentencia.setDouble(7, visual.getPulgadas());
                sentencia.setInt(8, mapearIdTipoCable(visual.getTipoCable()));
                sentencia.setNull(9, Types.INTEGER);
                sentencia.setNull(10, Types.INTEGER);
                sentencia.setNull(11, Types.INTEGER);
                sentencia.setNull(12, Types.BOOLEAN);
                sentencia.setNull(13, Types.BOOLEAN);

            } else if (equipo instanceof EquipoSonido) {
                EquipoSonido sonido = (EquipoSonido) equipo;

                sentencia.setInt(2, 2);
                sentencia.setNull(7, Types.DECIMAL);
                sentencia.setNull(8, Types.INTEGER);
                sentencia.setInt(9, sonido.getWatts());
                sentencia.setInt(10, sonido.getCantMicrofonos());
                sentencia.setNull(11, Types.INTEGER);
                sentencia.setNull(12, Types.BOOLEAN);
                sentencia.setBoolean(13, sonido.isRequiereOperador());

            } else if (equipo instanceof EquipoIluminacion) {
                EquipoIluminacion iluminacion = (EquipoIluminacion) equipo;

                sentencia.setInt(2, 3);
                sentencia.setNull(7, Types.DECIMAL);
                sentencia.setNull(8, Types.INTEGER);
                sentencia.setNull(9, Types.INTEGER);
                sentencia.setNull(10, Types.INTEGER);
                sentencia.setInt(11, iluminacion.getFocos());
                sentencia.setBoolean(12, iluminacion.isUsaDmx());
                sentencia.setBoolean(13, iluminacion.isRequiereOperador());

            } else {
                throw new IllegalArgumentException("Tipo de equipo no válido");
            }

            sentencia.executeUpdate();
        }
    }

    @Override
    public void actualizar(EquipoAudiovisual equipo) throws SQLException {
        String sql = "UPDATE equipo SET id_cliente = ?, id_tipo_equipo = ?, id_estado = ?, " +
                "codigo = ?, dias_arriendo = ?, cantidad = ?, pulgadas = ?, " +
                "id_tipo_cable = ?, watts = ?, cant_microfonos = ?, focos = ?, " +
                "usa_dmx = ?, requiere_operador = ? WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)) {

            sentencia.setInt(1, equipo.getIdCliente());
            sentencia.setInt(3, mapearIdEstado(equipo.getEstado()));
            sentencia.setString(4, equipo.getCodigo());
            sentencia.setInt(5, equipo.getDiasArriendo());
            sentencia.setInt(6, equipo.getCantidad());

            if (equipo instanceof EquipoVisual) {
                EquipoVisual visual = (EquipoVisual) equipo;

                sentencia.setInt(2, 1);
                sentencia.setDouble(7, visual.getPulgadas());
                sentencia.setInt(8, mapearIdTipoCable(visual.getTipoCable()));
                sentencia.setNull(9, Types.INTEGER);
                sentencia.setNull(10, Types.INTEGER);
                sentencia.setNull(11, Types.INTEGER);
                sentencia.setNull(12, Types.BOOLEAN);
                sentencia.setNull(13, Types.BOOLEAN);

            } else if (equipo instanceof EquipoSonido) {
                EquipoSonido sonido = (EquipoSonido) equipo;

                sentencia.setInt(2, 2);
                sentencia.setNull(7, Types.DECIMAL);
                sentencia.setNull(8, Types.INTEGER);
                sentencia.setInt(9, sonido.getWatts());
                sentencia.setInt(10, sonido.getCantMicrofonos());
                sentencia.setNull(11, Types.INTEGER);
                sentencia.setNull(12, Types.BOOLEAN);
                sentencia.setBoolean(13, sonido.isRequiereOperador());

            } else if (equipo instanceof EquipoIluminacion) {
                EquipoIluminacion iluminacion = (EquipoIluminacion) equipo;

                sentencia.setInt(2, 3);
                sentencia.setNull(7, Types.DECIMAL);
                sentencia.setNull(8, Types.INTEGER);
                sentencia.setNull(9, Types.INTEGER);
                sentencia.setNull(10, Types.INTEGER);
                sentencia.setInt(11, iluminacion.getFocos());
                sentencia.setBoolean(12, iluminacion.isUsaDmx());
                sentencia.setBoolean(13, iluminacion.isRequiereOperador());

            } else {
                throw new IllegalArgumentException("Tipo de equipo no válido");
            }

            sentencia.setInt(14, equipo.getId());
            sentencia.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM equipo WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)) {

            sentencia.setInt(1, id);
            sentencia.executeUpdate();
        }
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
