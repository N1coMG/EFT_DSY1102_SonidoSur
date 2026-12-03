package cl.duoc.sonidosur.sonidosureventos.repository;

import cl.duoc.sonidosur.sonidosureventos.modelo.Cliente;
import cl.duoc.sonidosur.sonidosureventos.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository extends RepositorioBase<Cliente>{

    @Override
    public List<Cliente> obtenerTodo() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()){

            while (resultado.next()) {

                int idCliente = resultado.getInt("id");
                int tipoCliente = resultado.getInt("id_tipo_cliente");
                int runCliente = resultado.getInt("rut_cliente");
                String dvCliente = resultado.getString("dv_cliente");
                String nombreCliente = resultado.getString("nombre_cli");
                String apellidoCliente = resultado.getString("apellido_cli");
                String celularCliente = resultado.getString("celular_cliente");
                String emailCliente = resultado.getString("correo_electronico");

                String tipo;
                if (tipoCliente == 1) {
                    tipo = "PERSONA";
                } else if (tipoCliente == 2) {
                    tipo = "EMPRESA";
                } else {
                    throw new SQLException("Tipo de Cliente desconocido en BD");
                }
                Cliente cliente = new Cliente(idCliente,
                        runCliente,
                        dvCliente,
                        nombreCliente,
                        apellidoCliente,
                        emailCliente,
                        tipo,
                        celularCliente);
                lista.add(cliente);
            }
        }
        return lista;
    }

    @Override
    public void insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (id_tipo_cliente, rut_cliente, dv_cliente, " +
                "nombre_cli, apellido_cli, celular_cliente, correo_electronico) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)){

            sentencia.setInt(2, cliente.getRunCliente());
            sentencia.setString(3, cliente.getDvCliente());
            sentencia.setString(4, cliente.getNombreCliente());
            sentencia.setString(5, cliente.getApellidoCliente());
            sentencia.setString(6, cliente.getCelularCliente());
            sentencia.setString(7, cliente.getEmailCliente());

            sentencia.setInt(1, obtenerIdTipoCliente(cliente));
            sentencia.executeUpdate();
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET rut_cliente = ?, dv_cliente = ?, nombre_cli = ?, " +
                "apellido_cli = ?, celular_cliente = ?, correo_electronico = ?, id_tipo_cliente = ? " +
                "WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)){

            sentencia.setInt(1, cliente.getRunCliente());
            sentencia.setString(2, cliente.getDvCliente());
            sentencia.setString(3, cliente.getNombreCliente());
            sentencia.setString(4, cliente.getApellidoCliente());
            sentencia.setString(5, cliente.getCelularCliente());
            sentencia.setString(6, cliente.getEmailCliente());

            sentencia.setInt(7, obtenerIdTipoCliente(cliente));
            sentencia.setInt(8, cliente.getIdCliente());
            sentencia.executeUpdate();
        }
    }

    private int obtenerIdTipoCliente(Cliente cliente) {
        if ("PERSONA".equals(cliente.getTipoCliente())) {
            return 1;
        }
        if ("EMPRESA".equals(cliente.getTipoCliente())) {
            return 2;
        }
        throw new IllegalArgumentException("Tipo de cliente no válido");
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM cliente WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement sentencia = conn.prepareStatement(sql)){

            sentencia.setInt(1, id);
            sentencia.executeUpdate();
        }
    }
}
