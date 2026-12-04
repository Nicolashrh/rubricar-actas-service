package cl.duoc.ecoreporte.actas.exception;

public class FolioDuplicadoException extends RuntimeException {
    public FolioDuplicadoException(String folio) {
        super("Ya existe un acta con el folio " + folio);
    }
}
