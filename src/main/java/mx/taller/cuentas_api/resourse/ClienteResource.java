package mx.taller.cuentas_api.resourse;

import java.net.URI;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import mx.taller.cuentas_api.dto.ClienteRequest;
import mx.taller.cuentas_api.model.Cliente;
import mx.taller.cuentas_api.service.ClienteService;

@Component
@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

	private final ClienteService clienteService;

	public ClienteResource(ClienteService clienteService) {
		this.clienteService = clienteService;
	}

	@GET
	public Response listar() {
		List<Cliente> clientes = clienteService.listarTodos();
		return Response.ok(clientes).build();
	}

	@GET
	@Path("/{id}")
	public Response obtenerPorId(@PathParam("id") Long id) {
		Cliente cliente = clienteService.buscarPorId(id);
		return Response.ok(cliente).build();
	}

	@POST
	public Response crear(ClienteRequest dto, @Context UriInfo uriInfo) {
		Cliente creado = clienteService.crear(dto);
		URI location = uriInfo.getAbsolutePathBuilder()
				.path(String.valueOf(creado.getId()))
				.build();
		return Response.created(location).entity(creado).build();
	}

	@PUT
	@Path("/{id}")
	public Response actualizar(@PathParam("id") Long id, ClienteRequest dto) {
		Cliente actualizado = clienteService.actualizar(id, dto);
		return Response.ok(actualizado).build();
	}

	@DELETE
	@Path("/{id}")
	public Response eliminar(@PathParam("id") Long id) {
		clienteService.eliminar(id);
		return Response.noContent().build();
	}
}
