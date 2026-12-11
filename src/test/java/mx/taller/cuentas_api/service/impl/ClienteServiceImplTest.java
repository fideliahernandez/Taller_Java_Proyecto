package mx.taller.cuentas_api.service.impl;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.dto.ClienteRequest;
import mx.taller.cuentas_api.exception.ClienteNoEncontradoException;
import mx.taller.cuentas_api.exception.CorreoDuplicadoException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Cliente;
import mx.taller.cuentas_api.repository.ClienteRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteServiceImplTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteServiceImpl clienteService;

    @Test
    void crear_correcto() {
        ClienteRequest dto = new ClienteRequest();
        dto.setNombre("Ana López");
        dto.setCorreo("ana@correo.com");

        when(clienteRepository.existsByCorreo("ana@correo.com")).thenReturn(false);
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(invocation -> {
            Cliente cliente = invocation.getArgument(0);
            cliente.setId(1L);
            return cliente;
        });

        Cliente resultado = clienteService.crear(dto);

        assertNotNull(resultado.getId());
        assertEquals("Ana López", resultado.getNombre());
        assertTrue(resultado.isActivo());
        verify(clienteRepository).save(any(Cliente.class));
    }

    @Test
    void crear_correoSinArroba_lanzaExcepcion() {
        ClienteRequest dto = new ClienteRequest();
        dto.setNombre("Ana López");
        dto.setCorreo("anacorreo.com");

        assertNotNull(assertThrows(DatoInvalidoException.class, () -> clienteService.crear(dto)));
        verify(clienteRepository, never()).save(any());
    }

    @Test
    void crear_correoRepetido_lanzaExcepcion() {
        ClienteRequest dto = new ClienteRequest();
        dto.setNombre("Ana López");
        dto.setCorreo("ana@correo.com");

        when(clienteRepository.existsByCorreo("ana@correo.com")).thenReturn(true);

        assertNotNull(assertThrows(CorreoDuplicadoException.class, () -> clienteService.crear(dto)));
        verify(clienteRepository, never()).save(any());
    }

    @Test
    void buscarPorId_correcto() {
        Cliente cliente = new Cliente("Carlos", "carlos@correo.com");
        cliente.setId(1L);

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Cliente encontrado = clienteService.buscarPorId(1L);

        assertEquals(1L, encontrado.getId());
        assertEquals("Carlos", encontrado.getNombre());
    }

    @Test
    void buscarPorId_noEncontrado_lanzaExcepcion() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertNotNull(assertThrows(ClienteNoEncontradoException.class, () -> clienteService.buscarPorId(99L)));
    }

}