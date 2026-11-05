package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class Barco {

    private Tipo tipo;
    private List<Celda> celdas;

    public Barco(Tipo tipo) throws BatallaException {
        this.tipo = tipo;
        this.celdas = new ArrayList<>();

        validar();
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getTamano() {
        return tipo.getTamano();
    }

    public List<Celda> getCeldas() {
    return new ArrayList<>(celdas);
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

    public void validar() throws BatallaException {

        if (tipo == null) {
            throw new BatallaException(
                    "El barco debe tener un tipo");
        }
    }

}
