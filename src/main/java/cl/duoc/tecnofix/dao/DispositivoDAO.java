package cl.duoc.tecnofix.dao;

import cl.duoc.tecnofix.model.Dispositivo;
import java.util.List;

public interface DispositivoDAO {
    void guardar(Dispositivo dispositivo) throws PersistenciaException;
    void actualizar(Dispositivo dispositivo) throws PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;
    List<Dispositivo> listarTodos() throws PersistenciaException;
}