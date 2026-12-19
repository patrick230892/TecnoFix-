package cl.duoc.tecnofix.dao;

import cl.duoc.tecnofix.model.Cliente;
import java.util.List;

public interface ClienteDAO {
    void guardar(Cliente cliente) throws PersistenciaException;
    List<Cliente> listarTodos() throws PersistenciaException;
    Cliente buscarPorRut(String rut) throws PersistenciaException;
}