
package uy.edu.ort.batallanaval.modelo;

public class Disparo {

    private Celda celda;
    private ResultadoDisparo resultado;

    public Disparo(Celda celda, ResultadoDisparo resultado) {
        this.celda = celda;
        this.resultado = resultado;
    }

    public Celda getCelda() {
        return celda;
    }

    public ResultadoDisparo getResultado() {
        return resultado;
    }

    public int getX() {
        return celda.getX();
    }

    public int getY() {
        return celda.getY();
    }
}
