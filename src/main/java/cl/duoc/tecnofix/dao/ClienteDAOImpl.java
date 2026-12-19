package cl.duoc.tecnofix.dao;

import cl.duoc.tecnofix.conexion.ConexionBD;
import cl.duoc.tecnofix.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public void guardar(Cliente cliente) throws PersistenciaException {
        String sql = "INSERT INTO clientes (rut, nombre, telefono, correo) VALUES (?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE nombre = VALUES(nombre), telefono = VALUES(telefono), correo = VALUES(correo)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Cliente> listarTodos() throws PersistenciaException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT rut, nombre, telefono, correo FROM clientes ORDER BY nombre";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                ));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar clientes: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Cliente buscarPorRut(String rut) throws PersistenciaException {
        String sql = "SELECT rut, nombre, telefono, correo FROM clientes WHERE rut = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getString("rut"),
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getString("correo")
                    );
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar cliente: " + e.getMessage(), e);
        }
        return null;
    }
}