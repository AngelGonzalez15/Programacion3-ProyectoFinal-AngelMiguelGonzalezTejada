package Model;


public class InvasorElite extends Invasor {

    private static final long serialVersionUID = 1L;

    public InvasorElite(double x, double y) {
        super(x, y);
    }

    @Override
    public int getPuntos() {
        return 30;
    }

    @Override
    public double getProbabilidadDisparo() {
        return 0.9;
    }

    @Override
    public int getTipo() {
        return 3;
    }
}