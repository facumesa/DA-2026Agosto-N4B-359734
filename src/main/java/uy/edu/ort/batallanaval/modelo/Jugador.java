package uy.edu.ort.batallanaval.modelo;

public abstract class Jugador {

    private Oceano oceano;
    private Flota flota;

    public Jugador(Oceano oceano, Flota flota) {
        this.oceano = oceano;
        this.flota = flota;
    }

    public Oceano getOceano() {
        return oceano;
    }

    public Flota getFlota() {
        return flota;
    }
}
