package cl.duoc.ecoreporte.actas.exception;

public class ActaNoEncontradaException extends RuntimeException {
    public ActaNoEncontradaException(Long id) {
        super("No existe un acta con id " + id);
    }
}
