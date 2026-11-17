
package uy.edu.ort.batallanaval.modelo.estados;

import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Ronda;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class EstadoGanada extends EstadoBatalla {

    public EstadoGanada(Batalla batalla) {
        super(batalla);
    }

    @Override
    public Ronda jugarRonda(int x, int y) throws BatallaException {
        throw new BatallaException("La batalla ya fue ganada");
    }

    @Override
    public boolean posicionarBarcoHumano(
            Barco barco, int x, int y, boolean horizontal)
            throws BatallaException {

        throw new BatallaException("La batalla ya terminó");
    }

    @Override
    public void reiniciarPosicionesHumanas() throws BatallaException {
        throw new BatallaException("La batalla ya terminó");
    }

    @Override
    public void posicionarFlotaMaquina() throws BatallaException {
        throw new BatallaException("La batalla ya terminó");
    }

    @Override
    public void iniciarCombate() throws BatallaException {
        throw new BatallaException("La batalla ya terminó");
    }

    @Override
    public boolean revelarFlotaEnemiga() throws BatallaException {
        return false;
    }

    @Override
    public boolean estaGanada() {
        return true;
    }
}
