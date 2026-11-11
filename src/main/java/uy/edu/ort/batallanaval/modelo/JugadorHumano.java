package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class JugadorHumano extends Jugador {

    public JugadorHumano(Oceano oceano, Flota flota) throws BatallaException {
        super(oceano, flota);
    }

    @Override
    public Disparo disparar(Oceano oceanoRival, Celda objetivo)
            throws BatallaException {

        if (objetivo == null) {
            throw new BatallaException("Debe seleccionar una celda");
        }

        return oceanoRival.realizarDisparo(
                objetivo.getX(), objetivo.getY());
    }

}
