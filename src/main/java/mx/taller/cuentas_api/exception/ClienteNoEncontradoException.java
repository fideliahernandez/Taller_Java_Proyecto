package mx.taller.cuentas_api.exception;

public class ClienteNoEncontradoException extends RecursoNoEncontradoException {
    public ClienteNoEncontradoException(Long Id) {
    super("Cliente no encontrado con Id:" + Id);
}
}
