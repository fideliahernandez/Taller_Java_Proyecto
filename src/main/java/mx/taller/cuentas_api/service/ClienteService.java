package mx.taller.cuentas_api.service;

import java.util.List;

import mx.taller.cuentas_api.dto.ClienteRequest;
import mx.taller.cuentas_api.model.Cliente;

public interface ClienteService {

    List<Cliente> listarTodos();

    Cliente buscarPorId(Long id);

    Cliente crear(ClienteRequest dto);

    Cliente actualizar(Long id, ClienteRequest dto);

    void eliminar(Long id);
}