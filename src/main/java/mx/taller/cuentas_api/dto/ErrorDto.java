package mx.taller.cuentas_api.dto;

import java.util.Locale;
import java.util.Objects;

public class ErrorDto {

    private final String codigo;
    private final String mensaje;

    public ErrorDto(String codigo, String mensaje) {
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public static String codigoDe(RuntimeException exception) {
        RuntimeException error = Objects.requireNonNull(exception, "exception");
        String nombre = error.getClass().getSimpleName();
        if (nombre.endsWith("Exception")) {
            nombre = nombre.substring(0, nombre.length() - "Exception".length());
        }
        return nombre.replaceAll("([a-z0-9])([A-Z])", "$1_$2").toUpperCase(Locale.ROOT);
    }
}