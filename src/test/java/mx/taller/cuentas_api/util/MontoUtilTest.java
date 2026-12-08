
package mx.taller.cuentas_api.util;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;

class MontoUtilTest {

    @Test
    @DisplayName("Refactor: un monto mayor que cero es válido")
    void montoPositivoEsValido() {
        assertDoesNotThrow(() -> MontoUtil.validarPositivo(new BigDecimal("0.01")));
    }

    @Test
    @DisplayName("Refactor: cero, un monto negativo o nulo son inválidos")
    void montoNoPositivoEsInvalido() {
        String mensaje = "El monto debe ser mayor que cero";
        assertEquals(mensaje, assertThrows(MontoInvalidoException.class,
            () -> MontoUtil.validarPositivo(BigDecimal.ZERO)).getMessage());
        assertEquals(mensaje, assertThrows(MontoInvalidoException.class,
            () -> MontoUtil.validarPositivo(new BigDecimal("-5"))).getMessage());
        assertEquals(mensaje, assertThrows(MontoInvalidoException.class,
            () -> MontoUtil.validarPositivo(null)).getMessage());
    }

    @Test
    @DisplayName("Refactor: un monto inválido también es un dato inválido (jerarquía)")
    void montoInvalidoEsUnDatoInvalido() {
        assertEquals("El monto debe ser mayor que cero",
            assertThrows(DatoInvalidoException.class,
                () -> MontoUtil.validarPositivo(BigDecimal.ZERO)).getMessage());
    }
}