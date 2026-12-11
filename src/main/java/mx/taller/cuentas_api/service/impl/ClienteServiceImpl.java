package mx.taller.cuentas_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas_api.dto.ClienteRequest;
import mx.taller.cuentas_api.exception.ClienteNoEncontradoException;
import mx.taller.cuentas_api.exception.CorreoDuplicadoException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Cliente;
import mx.taller.cuentas_api.repository.ClienteRepository;
import mx.taller.cuentas_api.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

	private final ClienteRepository clienteRepository;

	public ClienteServiceImpl(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	@Override
	public List<Cliente> listarTodos() {
		return clienteRepository.findAll();
	}

	@Override
	public Cliente buscarPorId(Long id) {
		return clienteRepository.findById(id)
				.orElseThrow(() -> new ClienteNoEncontradoException(id));
	}

	@Override
	public Cliente crear(ClienteRequest dto) {
		validarCorreo(dto.getCorreo());

		if (clienteRepository.existsByCorreo(dto.getCorreo())) {
			throw new CorreoDuplicadoException(dto.getCorreo());
		}

		Cliente cliente = new Cliente();
		cliente.setNombre(dto.getNombre());
		cliente.setCorreo(dto.getCorreo());
		cliente.setActivo(true);

		return clienteRepository.save(cliente);
	}

	@Override
	public Cliente actualizar(Long id, ClienteRequest dto) {
		Cliente clienteExistente = buscarPorId(id);

		validarCorreo(dto.getCorreo());

		if (!clienteExistente.getCorreo().equals(dto.getCorreo())
				&& clienteRepository.existsByCorreo(dto.getCorreo())) {
			throw new CorreoDuplicadoException(dto.getCorreo());
		}

		clienteExistente.setNombre(dto.getNombre());
		clienteExistente.setCorreo(dto.getCorreo());
		if (dto.getActivo() != null) {
			clienteExistente.setActivo(dto.getActivo());
		}

		return clienteRepository.save(clienteExistente);
	}

	@Override
	public void eliminar(Long id) {
		Cliente cliente = buscarPorId(id);
		clienteRepository.delete(cliente);
	}

	private void validarCorreo(String correo) {
		if (correo == null || !correo.contains("@")) {
			throw new DatoInvalidoException("El correo debe contener @");
		}
	}
}
