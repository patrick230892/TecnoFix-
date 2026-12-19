package cl.duoc.tecnofix.dao;

import cl.duoc.tecnofix.conexion.ConexionBD;
import cl.duoc.tecnofix.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DispositivoDAOImpl implements DispositivoDAO {

    @Override
    public void guardar(Dispositivo d) throws PersistenciaException {
        String sql = "INSERT INTO dispositivos (codigo, tipo, marca, modelo, falla, estado, costo_estimado, detalle_extra, rut_cliente) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getCodigo());
            ps.setString(2, d.getTipo());
            ps.setString(3, d.getMarca());
            ps.setString(4, d.getModelo());
            ps.setString(5, d.getFalla());
            ps.setString(6, d.getEstado().name());
            ps.setInt(7, d.getCostoEstimado());
            ps.setString(8, d.getDetalleExtra());
            ps.setString(9, d.getRutCliente());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar dispositivo: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Dispositivo d) throws PersistenciaException {
        String sql = "UPDATE dispositivos SET tipo = ?, marca = ?, modelo = ?, falla = ?, estado = ?, " +
                "costo_estimado = ?, detalle_extra = ?, rut_cliente = ? WHERE codigo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getTipo());
            ps.setString(2, d.getMarca());
            ps.setString(3, d.getModelo());
            ps.setString(4, d.getFalla());
            ps.setString(5, d.getEstado().name());
            ps.setInt(6, d.getCostoEstimado());
            ps.setString(7, d.getDetalleExtra());
            ps.setString(8, d.getRutCliente());
            ps.setString(9, d.getCodigo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar dispositivo: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM dispositivos WHERE codigo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar dispositivo: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Dispositivo> listarTodos() throws PersistenciaException {
        List<Dispositivo> lista = new ArrayList<>();
        String sql = "SELECT codigo, tipo, marca, modelo, falla, estado, costo_estimado, detalle_extra, rut_cliente " +
                "FROM dispositivos ORDER BY codigo";
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String tipo = rs.getString("tipo");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String falla = rs.getString("falla");
                EstadoDispositivo estado = EstadoDispositivo.valueOf(rs.getString("estado"));
                int costo = rs.getInt("costo_estimado");
                String detalle = rs.getString("detalle_extra");
                String rutCliente = rs.getString("rut_cliente");

                Dispositivo dispositivo = switch (tipo.toUpperCase()) {
                    case "SMARTPHONE" -> new Smartphone(codigo, marca, modelo, falla, estado, costo, detalle, rutCliente);
                    case "CONSOLA" -> new Consola(codigo, marca, modelo, falla, estado, costo, detalle, rutCliente);
                    default -> new Notebook(codigo, marca, modelo, falla, estado, costo, detalle, rutCliente);
                };
                lista.add(dispositivo);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar dispositivos: " + e.getMessage(), e);
        }
        return lista;
    }
}