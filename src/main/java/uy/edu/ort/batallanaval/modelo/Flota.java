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

    public boolean estaHundida() {

        if (barcos.isEmpty()) {
            return false;
        }

        for (Barco barco : barcos) {

            if (!barco.estaHundido()) {
                return false;
            }
        }

        return true;
    }

    public boolean estaPosicionada() {

    if (barcos.isEmpty()) {
        return false;
    }

    for (Barco barco : barcos) {
        if (!barco.estaPosicionado()) {
            return false;
        }
    }

    return true;
}

    public int getTamanoTotal() {

        int total = 0;

        for (Barco barco : barcos) {
            total += barco.getTamano();
        }

        return total;
    }

    public int getPartesSanas() {
        int total = 0;

        for (Barco barco : barcos) {
            total += barco.getPartesSanas();
        }

        return total;
    }

    public boolean contieneBarco(Barco barco) {
        return barcos.contains(barco);
    }

    public List<Barco> getBarcos() {
        return new ArrayList<>(barcos);
    }

}
