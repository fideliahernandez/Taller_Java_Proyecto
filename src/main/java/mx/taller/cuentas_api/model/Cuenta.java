package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.util.MontoUtil;

@Getter
public class Cuenta {
    private Long id;
    private final String numero;
    private String titular;
    private BigDecimal saldo;
    private EstatusCuenta estatus;

    public Cuenta(String numero, String titular, BigDecimal saldo) {
        validarTitular(titular);
        if (saldo == null || saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }
        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
        this.estatus = EstatusCuenta.ACTIVA;
    }

    public void actualizarTitular(String titular) {
        validarTitular(titular);
        this.titular = titular;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void abonar(BigDecimal monto) {
        validarCuentaActiva();
        MontoUtil.validarPositivo(monto);
        saldo = saldo.add(monto);
    }

    public void cargar(BigDecimal monto) {
        validarCuentaActiva();
        MontoUtil.validarPositivo(monto);
        if(saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo Insuficiente");
        }
        saldo = saldo.subtract(monto);
    }

    public void bloquear() {
        estatus = EstatusCuenta.BLOQUEADA;
    }

    public void desbloquear() {
        estatus = EstatusCuenta.ACTIVA;
    }

    private void validarCuentaActiva() {
        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta está bloqueada");
        }
    }

    private void validarTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }
    }
}
