package exception;
/** Error de validación de datos del dominio. */
public class DatoInvalidoException extends IllegalArgumentException {
    public DatoInvalidoException(String mensaje) { super(mensaje); }
}
