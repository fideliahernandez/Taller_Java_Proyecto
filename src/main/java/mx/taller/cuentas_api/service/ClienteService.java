package mx.taller.cuentas_api.service;

import java.util.List;

import mx.taller.cuentas_api.model.Cliente;

// esta interfaz define los metodos para gestionar clases
public interface ClienteService {
    List<Cliente> listarTodos();
    Cliente buscarPorId(Long id);
    Cliente crear(Cliente cliente);
    Cliente actualizar(Long id, Cliente cliente);
    void eliminar(Long id);
}
