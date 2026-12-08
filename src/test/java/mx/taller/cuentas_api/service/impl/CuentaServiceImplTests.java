package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.repository.CuentaRepository;
import mx.taller.cuentas_api.service.NumeroCuentaService;

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTests {

    @Mock
    private NumeroCuentaService numeroCuentaService;

    @Mock
    private CuentaRepository cuentaRepository;

    @InjectMocks
    private CuentaServiceImpl cuentaService;

    @Test
    void abrirGeneraNumeroYGuardaLaCuenta() {
        when(numeroCuentaService.siguiente()).thenReturn("1000000000");
        when(cuentaRepository.save(any(Cuenta.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Cuenta cuenta = cuentaService.abrir("Ana López", new BigDecimal("100.00"));

        assertEquals("1000000000", cuenta.getNumero());
        assertEquals("Ana López", cuenta.getTitular());
        assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()));
        verify(cuentaRepository).save(cuenta);
    }

        


}