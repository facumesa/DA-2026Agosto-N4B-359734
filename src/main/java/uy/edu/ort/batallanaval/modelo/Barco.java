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
}

