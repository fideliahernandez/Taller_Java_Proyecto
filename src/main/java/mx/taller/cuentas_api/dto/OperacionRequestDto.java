package mx.taller.cuentas_api.dto;

import java.math.BigDecimal;

public class OperacionRequestDto {

    private BigDecimal monto;

    public OperacionRequestDto() {
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
}