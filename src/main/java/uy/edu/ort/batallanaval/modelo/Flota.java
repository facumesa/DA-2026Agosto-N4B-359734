package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

public class Flota {

    private List<Barco> barcos;

    public Flota() {
        this.barcos = new ArrayList<>();
    }

    public void agregarBarco(Barco barco) {
        barcos.add(barco);
    }

    public int cantidadBarcos() {
        return barcos.size();
    }
}
