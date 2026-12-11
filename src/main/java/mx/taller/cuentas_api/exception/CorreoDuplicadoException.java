package mx.taller.cuentas_api.exception;

public class CorreoDuplicadoException extends ReglaNegocioException {
    public CorreoDuplicadoException(String correo) {
        super("Correo duplicado: " + correo);
    }
}
