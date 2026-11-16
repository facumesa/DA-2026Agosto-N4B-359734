package uy.edu.ort.batallanaval.modelo.estados;

import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Ronda;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public abstract class EstadoBatalla {

    private Batalla batalla;

    public EstadoBatalla(Batalla batalla) {
        this.batalla = batalla;
    }

    public Batalla getBatalla() {
        return batalla;
    }

    public abstract boolean posicionarBarcoHumano(Barco barco, int x, int y, boolean horizontal)
            throws BatallaException;

    public abstract void reiniciarPosicionesHumanas() throws BatallaException;

    public abstract void posicionarFlotaMaquina() throws BatallaException;

    public abstract void iniciarCombate() throws BatallaException;

    public abstract Ronda jugarRonda(int x, int y) throws BatallaException;

    public abstract boolean revelarFlotaEnemiga() throws BatallaException;

    public boolean estaGanada() { return false; }

    public boolean estaPerdida() { return false; }

}
