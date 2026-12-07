package Utils;



public class ArchivoJuegoException extends Exception {

    private static final long serialVersionUID = 1L;

    public ArchivoJuegoException(String mensaje) {
        super(mensaje);
    }

    public ArchivoJuegoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}