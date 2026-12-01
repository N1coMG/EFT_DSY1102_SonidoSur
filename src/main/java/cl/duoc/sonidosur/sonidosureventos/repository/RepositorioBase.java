package cl.duoc.sonidosur.sonidosureventos.repository;

import java.sql.SQLException;
import java.util.List;

public abstract class RepositorioBase<T> {

    public abstract List<T> obtenerTodo() throws SQLException;

    public abstract void insertar(T entidad) throws SQLException;

    public abstract void actualizar(T entidad) throws SQLException;

    public abstract void eliminar(T entidad) throws SQLException;
}
