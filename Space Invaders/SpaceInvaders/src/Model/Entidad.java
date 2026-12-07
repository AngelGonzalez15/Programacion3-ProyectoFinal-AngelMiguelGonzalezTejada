package Model;

import java.io.Serializable;


public abstract class Entidad implements Serializable {

    private static final long serialVersionUID = 1L;

    protected double x;
    protected double y;
    private final double ancho;
    private final double alto;
    private boolean activo;

    public Entidad(double x, double y, double ancho, double alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.activo = true;
    }

   
    public abstract void actualizar(double dt);

    
    public boolean colisionaCon(Entidad otra) {
        return activo && otra.activo
                && x < otra.x + otra.ancho
                && x + ancho > otra.x
                && y < otra.y + otra.alto
                && y + alto > otra.y;
    }

    public void desactivar() {
        activo = false;
    }

    public boolean estaActivo() {
        return activo;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }

    public double getCentroX() {
        return x + ancho / 2;
    }
}
    

