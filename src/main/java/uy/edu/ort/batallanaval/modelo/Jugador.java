package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public abstract class Jugador {

    private Oceano oceano;
    private Flota flota;

    public Jugador(Oceano oceano, Flota flota) throws BatallaException {
        this.oceano = oceano;
        this.flota = flota;

        validar();
    }

    public abstract Disparo disparar(Oceano oceanoRival, Celda objetivo)
            throws BatallaException;

    public Oceano getOceano() {
        return oceano;
    }

    public Flota getFlota() {
        return flota;
    }

    public void validar() throws BatallaException {

        if (oceano == null) {
            throw new BatallaException(
                    "El jugador debe tener un océano");
        }

        if (flota == null) {
            throw new BatallaException(
                    "El jugador debe tener una flota");
        }
    }
}
