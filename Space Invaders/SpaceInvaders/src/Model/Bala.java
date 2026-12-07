package Model;



public class Bala extends Entidad {

    private static final long serialVersionUID = 1L;

    public static final double ANCHO = 4;
    public static final double ALTO = 12;

    private final double velocidad; 
    private final boolean delJugador;

    public Bala(double x, double y, double velocidad, boolean delJugador) {
        super(x, y, ANCHO, ALTO);
        this.velocidad = velocidad;
        this.delJugador = delJugador;
    }

    @Override
    public void actualizar(double dt) {
        y += velocidad * dt;
    }

    public boolean esDelJugador() {
        return delJugador;
    }
}