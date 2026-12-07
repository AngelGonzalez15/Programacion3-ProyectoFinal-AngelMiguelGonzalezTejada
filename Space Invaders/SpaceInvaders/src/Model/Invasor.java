package Model;


public abstract class Invasor extends Entidad {

    private static final long serialVersionUID = 1L;

    public static final double ANCHO = 40;
    public static final double ALTO = 30;

    public Invasor(double x, double y) {
        super(x, y, ANCHO, ALTO);
    }

    
    public void mover(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void actualizar(double dt) {
        
    }

    public abstract int getPuntos();

    
    public abstract double getProbabilidadDisparo();

    
    public abstract int getTipo();
}
