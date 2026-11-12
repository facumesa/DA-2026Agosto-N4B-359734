
package uy.edu.ort.batallanaval.modelo.estados;

import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Ronda;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class EstadoPreparacion extends EstadoBatalla {

    public EstadoPreparacion(Batalla batalla) {
        super(batalla);
    }

    @Override
    public boolean posicionarBarcoHumano(
            Barco barco, int x, int y, boolean horizontal)
            throws BatallaException {

        return getBatalla().ejecutarPosicionarBarcoHumano(
                barco, x, y, horizontal);
    }

    @Override
    public void reiniciarPosicionesHumanas()
            throws BatallaException {

        getBatalla().ejecutarReinicioPosicionesHumanas();
    }

    @Override
    public void posicionarFlotaMaquina()
            throws BatallaException {

        getBatalla().ejecutarPosicionarFlotaMaquina();
    }

    @Override
    public Ronda jugarRonda(int x, int y)
            throws BatallaException {

        throw new BatallaException(
                "No se puede disparar antes de iniciar el combate");
    }

    @Override
    public void iniciarCombate() throws BatallaException {

        if (!getBatalla().getFlotaHumana().estaPosicionada()) {
            throw new BatallaException(
                    "La flota humana no está completamente posicionada");
        }

        if (!getBatalla().getFlotaMaquina().estaPosicionada()) {
            throw new BatallaException(
                    "La flota de la máquina no está completamente posicionada");
        }

        getBatalla().cambiarEstado(new EstadoCombate(getBatalla()));
    }

    @Override
    public boolean revelarFlotaEnemiga() throws BatallaException {
        return false;
    }

}
