package cl.duoc.sonidosur.sonidosureventos.repository;

import cl.duoc.sonidosur.sonidosureventos.modelo.Cliente;
import cl.duoc.sonidosur.sonidosureventos.conexion.ConexionBD;
import java.sql.SQLException;
import java.util.List;

public class ClienteRepository extends RepositorioBase<Cliente>{

    @Override
    public List<Cliente> obtenerTodo() throws SQLException {
        return List.of();
    }

    @Override
    public void insertar(Cliente cliente) throws SQLException {

    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException {

    }

    @Override
    public void eliminar(Cliente cliente) throws SQLException {

    }
}
