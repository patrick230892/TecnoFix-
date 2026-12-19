package cl.duoc.tecnofix.repository;

import cl.duoc.tecnofix.dao.*;
import cl.duoc.tecnofix.model.Cliente;
import cl.duoc.tecnofix.model.Dispositivo;

import java.util.List;

public class TecnoFixRepository {
    private final ClienteDAO clienteDAO;
    private final DispositivoDAO dispositivoDAO;

    public TecnoFixRepository() {
        this.clienteDAO = new ClienteDAOImpl();
        this.dispositivoDAO = new DispositivoDAOImpl();
    }

    public void guardarCliente(Cliente cliente) throws PersistenciaException {
        clienteDAO.guardar(cliente);
    }

    public List<Cliente> listarClientes() throws PersistenciaException {
        return clienteDAO.listarTodos();
    }

    public Cliente buscarCliente(String rut) throws PersistenciaException {
        return clienteDAO.buscarPorRut(rut);
    }

    public void guardarDispositivo(Dispositivo dispositivo) throws PersistenciaException {
        dispositivoDAO.guardar(dispositivo);
    }

    public void actualizarDispositivo(Dispositivo dispositivo) throws PersistenciaException {
        dispositivoDAO.actualizar(dispositivo);
    }

    public void eliminarDispositivo(String codigo) throws PersistenciaException {
        dispositivoDAO.eliminar(codigo);
    }

    public List<Dispositivo> listarDispositivos() throws PersistenciaException {
        return dispositivoDAO.listarTodos();
    }
}