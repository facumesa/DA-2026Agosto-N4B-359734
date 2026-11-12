
package uy.edu.ort.batallanaval.modelo.estados;

import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Ronda;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class EstadoCombate extends EstadoBatalla {

    public EstadoCombate(Batalla batalla) {
        super(batalla);
    }

    @Override
    public boolean posicionarBarcoHumano(
            Barco barco, int x, int y, boolean horizontal)
            throws BatallaException {

        throw new BatallaException(
                "No se pueden posicionar barcos durante el combate");
    }

    @Override
    public void posicionarFlotaMaquina() throws BatallaException {

        throw new BatallaException(
                "No se puede posicionar la flota durante el combate");
    }

    @Override
    public void reiniciarPosicionesHumanas() throws BatallaException {

        throw new BatallaException(
                "No se pueden reiniciar posiciones durante el combate");
    }

    @Override
    public void iniciarCombate() throws BatallaException {

        throw new BatallaException(
                "La batalla ya está en combate");
    }

    @Override
    public Ronda jugarRonda(int x, int y) throws BatallaException {

        return getBatalla().ejecutarRondaCombate(x, y);
    }

    @Override
    public boolean revelarFlotaEnemiga() throws BatallaException {
        return false;
    }
}
