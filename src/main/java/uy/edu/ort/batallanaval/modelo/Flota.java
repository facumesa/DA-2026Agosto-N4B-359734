package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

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

    public int getCantidadBarcosHundidos() {
        int cantidad = 0;
        for (Barco barco : barcos) {
            if (barco.estaHundido()) {
                cantidad++;
            }
        }
        return cantidad;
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

    public List<String> getDescripcionBarcos() {

        List<String> descripciones = new ArrayList<>();

        for (Barco barco : barcos) {
            descripciones.add(
                    barco.getTipo().getNombre()
                            + " (" + barco.getTamano() + " celdas)");
        }

        return descripciones;
    }

    public Barco obtenerBarco(int indice) throws BatallaException {

        if (indice < 0 || indice >= barcos.size()) {
            throw new BatallaException("Barco inválido");
        }

        return barcos.get(indice);
    }

    public List<String> getBarcosDisponibles() {

        List<String> disponibles = new ArrayList<>();

        for (int i = 0; i < barcos.size(); i++) {

            Barco barco = barcos.get(i);

            if (barco.estaPosicionado()) {
                disponibles.add(null);
            } else {
                disponibles.add(
                        barco.getTipo().getNombre()
                                + " (" + barco.getTamano() + " celdas)");
            }
        }

        return disponibles;
    }

}
