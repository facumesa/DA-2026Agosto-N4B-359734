package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

public class Barco {

    private Tipo tipo;
    private List<Celda> celdas;

    public Barco(Tipo tipo) {
        this.tipo = tipo;
        this.celdas = new ArrayList<>();
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getTamano() {
        return tipo.getTamano();
    }

    public void agregarCelda(Celda celda) {
        celdas.add(celda);
    }

    public boolean estaPosicionado() {
        return celdas.size() == getTamano();
    }

    public boolean estaHundido() {

        if (!estaPosicionado()) {
            return false;
        }

        for (Celda celda : celdas) {

            if (!celda.fueDisparada()) {
                return false;
            }
        }

        return true;
    }

    public void desposicionar() {

        for (Celda celda : celdas) {
            celda.desocupar();
        }

        celdas.clear();
    }

    public int getPartesSanas() {

        int sanas = 0;

        for (Celda celda : celdas) {

            if (!celda.fueDisparada()) {
                sanas++;
            }
        }

        return sanas;
    }

}
