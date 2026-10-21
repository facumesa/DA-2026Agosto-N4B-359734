package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class JugadorHumano extends Jugador {

    public JugadorHumano(Oceano oceano, Flota flota) throws BatallaException {
        super(oceano, flota);
    }
}
