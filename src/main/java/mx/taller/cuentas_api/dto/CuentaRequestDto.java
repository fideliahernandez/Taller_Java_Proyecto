package mx.taller.cuentas_api.dto;

import java.math.BigDecimal;

public class CuentaRequestDto {

    private String titular;
    private BigDecimal saldoInicial;

    public CuentaRequestDto() {
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
    }
}