package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.exception.CuentaConSaldoException;
import mx.taller.cuentas_api.exception.CuentaNoEncontradaException;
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
    @DisplayName("P1: abrir genera número, crea la cuenta y la guarda")
    void abrirGeneraNumeroYGuardaLaCuenta() {
        when(numeroCuentaService.siguiente()).thenReturn("1000000000");
        when(cuentaRepository.save(any(Cuenta.class)))
                .thenAnswer(invocation -> {
                    Cuenta guardada = invocation.getArgument(0);
                    guardada.setId(1L);
                    return guardada;
                });

        Cuenta cuenta = cuentaService.abrir("Ana López", new BigDecimal("100.00"));

        assertAll(
                () -> assertEquals(1L, cuenta.getId()),
                () -> assertEquals("1000000000", cuenta.getNumero()),
                () -> assertEquals("Ana López", cuenta.getTitular()),
                () -> assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo())));
        verify(numeroCuentaService).siguiente();
        verify(cuentaRepository).save(cuenta);
    }

    @Test
    @DisplayName("P2: consultar devuelve la cuenta encontrada")
    void consultarDevuelveCuentaEncontrada() {
        Cuenta cuenta = cuentaGuardada(1L, BigDecimal.ZERO);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        assertSame(cuenta, cuentaService.consultar(1L));
    }

    @Test
    @DisplayName("P3 (R5): consultar una cuenta inexistente lanza CuentaNoEncontradaException")
    void consultarCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        CuentaNoEncontradaException excepcion = assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.consultar(99L));

        assertEquals("No existe la cuenta con id 99", excepcion.getMessage());
    }

    @Test
    @DisplayName("P4: listar devuelve las cuentas del repositorio")
    void listarDevuelveCuentasDelRepositorio() {
        List<Cuenta> cuentas = List.of(cuentaGuardada(1L, BigDecimal.ZERO),
                cuentaGuardada(2L, BigDecimal.ZERO));
        when(cuentaRepository.findAll()).thenReturn(cuentas);

        assertEquals(2, cuentaService.listar().size());
    }

    @Test
    @DisplayName("P5 (R5): actualizar una cuenta inexistente no guarda")
    void actualizarCuentaInexistenteNoGuarda() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        CuentaNoEncontradaException excepcion = assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.actualizarTitular(99L, "Ana María López"));
        assertEquals("No existe la cuenta con id 99", excepcion.getMessage());
        verify(cuentaRepository, never()).save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P6: actualizar titular modifica y guarda la cuenta")
    void actualizarTitularModificaYGuarda() {
        Cuenta cuenta = cuentaGuardada(1L, BigDecimal.ZERO);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaRepository.save(cuenta)).thenReturn(cuenta);

        Cuenta actualizada = cuentaService.actualizarTitular(1L, "Ana María López");

        assertEquals("Ana María López", actualizada.getTitular());
        verify(cuentaRepository).save(cuenta);
    }

    @Test
    @DisplayName("P7 (R5): cerrar una cuenta inexistente no la elimina")
    void cerrarCuentaInexistenteNoElimina() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        CuentaNoEncontradaException excepcion = assertThrows(CuentaNoEncontradaException.class,
            () -> cuentaService.cerrar(99L));
        assertEquals("No existe la cuenta con id 99", excepcion.getMessage());
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P8: cerrar una cuenta con saldo cero la elimina")
    void cerrarCuentaSinSaldoLaElimina() {
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuentaGuardada(1L, BigDecimal.ZERO)));

        cuentaService.cerrar(1L);

        verify(cuentaRepository).deleteById(1L);
    }

    @Test
    @DisplayName("P9 (R6): cerrar una cuenta con saldo no la elimina")
    void cerrarCuentaConSaldoLanzaExcepcionYNoElimina() {
        when(cuentaRepository.findById(1L))
                .thenReturn(Optional.of(cuentaGuardada(1L, new BigDecimal("100.00"))));

        CuentaConSaldoException excepcion = assertThrows(CuentaConSaldoException.class,
            () -> cuentaService.cerrar(1L));
        assertEquals("No se puede cerrar una cuenta con saldo mayor que cero", excepcion.getMessage());
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P10: cerrar propaga el error del repositorio")
    void cerrarPropagaErrorDelRepositorio() {
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuentaGuardada(1L, BigDecimal.ZERO)));
        doThrow(new IllegalStateException("Fallo al borrar"))
                .when(cuentaRepository).deleteById(1L);

        IllegalStateException excepcion = assertThrows(IllegalStateException.class,
            () -> cuentaService.cerrar(1L));
        assertEquals("Fallo al borrar", excepcion.getMessage());
    }

    private Cuenta cuentaGuardada(Long id, BigDecimal saldo) {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", saldo);
        cuenta.setId(id);
        return cuenta;
    }
}