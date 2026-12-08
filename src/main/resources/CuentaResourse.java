package mx.taller.cuentas_api.resources;

import org.springframework.stereotype.Component;
import org.springframework.web.service.annotation.GetExchange;

import jakarta.ws.rs.Consumes;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;
import mx.taller.cuentas_api.model.Cuenta;

import mx.taller.cuentas_api.service.impl.CuentaServiceImpl;

@Component
@Path("/cuenta")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CuentaResourse {

    private final CuentaServiceImpl cuentaService;

    public CuentaResourse(CuentaServiceImpl cuentaService){
        this.cuentaService = cuentaService;
    }

    @GET
    public List<Cuenta> listar() {
        return cuentaService.listar();
    }
}

