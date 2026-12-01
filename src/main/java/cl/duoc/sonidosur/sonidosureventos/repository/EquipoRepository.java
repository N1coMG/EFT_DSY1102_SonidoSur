package cl.duoc.sonidosur.sonidosureventos.repository;

import cl.duoc.sonidosur.sonidosureventos.modelo.EquipoAudiovisual;
import cl.duoc.sonidosur.sonidosureventos.conexion.ConexionBD;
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
    public void eliminar(EquipoAudiovisual equipo) throws SQLException {

    }
}
