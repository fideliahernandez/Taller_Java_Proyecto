package mx.taller.cuentas_api.model;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach; // Revisa también si tu carpeta es "exception" o "exeption"
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.SaldoInsuficienteException;

public class CuentaTest {
    private Cuenta cuenta;

    @BeforeEach
    public void preparar() {
        cuenta = new Cuenta("1000000000", "Rocio Juárez", new BigDecimal("100.00"));
    }

    @Test
    @DisplayName("Ciclo 8 R3: Saldo Insuficiente")
    public void cargarMasQueElSaldoEsInsuficiente() {
        SaldoInsuficienteException excepcion = assertThrows(SaldoInsuficienteException.class, () -> {
            cuenta.cargar(new BigDecimal("100.01"));
        });
        assertEquals("Saldo Insuficiente", excepcion.getMessage());

        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }
}