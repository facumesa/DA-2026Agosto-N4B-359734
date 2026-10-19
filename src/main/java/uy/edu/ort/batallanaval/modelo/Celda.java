package uy.edu.ort.batallanaval.modelo;

public class Celda {

    private int x;
    private int y;
    private Barco barco;
    private boolean disparada;

    public Celda(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Barco getBarco() {
        return barco;
    }

    public boolean estaOcupada() {
        return barco != null;
    }

    public void ocupar(Barco barco) {
        this.barco = barco;
    }

    public boolean fueDisparada() {
        return disparada;
    }

    public void registrarDisparo() {
        disparada = true;
    }

    public void desocupar() {
        barco = null;
    }

}
