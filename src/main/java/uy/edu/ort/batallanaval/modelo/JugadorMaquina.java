package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class JugadorMaquina extends Jugador {

    private Tactica tactica;

    public JugadorMaquina(Oceano oceano, Flota flota) throws BatallaException {
        super(oceano, flota);
        this.tactica = new TacticaSecuencial();
    }

    @Override
    public Disparo disparar(Oceano oceanoRival, Celda objetivo)
            throws BatallaException {

        if (objetivo == null) {
            throw new BatallaException("No quedan celdas para disparar");
        }

        Disparo disparo = oceanoRival.realizarDisparo(
                objetivo.getX(), objetivo.getY());

        registrarResultado(disparo);

        return disparo;
    }

    public Celda elegirCeldaParaDisparar(Oceano oceano) {
        return tactica.elegirCelda(oceano);
    }

    public void setTactica(Tactica tactica) throws BatallaException {
        if (tactica == null) {
            throw new BatallaException("La táctica no puede ser nula");
        }

        this.tactica = tactica;
    }

    public void registrarResultado(Disparo disparo) {
        tactica.registrarResultado(disparo);
    }

    public boolean posicionarFlota() {

        for (Barco barco : getFlota().getBarcos()) {
            if (barco.estaPosicionado()) {
                return false;
            }
        }

        return posicionarBarcos(0);
    }

    private boolean posicionarBarcos(int indice) {

        List<Barco> barcos = getFlota().getBarcos();

        if (indice == barcos.size()) {
            return true;
        }

        Barco barco = barcos.get(indice);
        Oceano oceano = getOceano();

        int ancho = oceano.getAncho();
        int alto = oceano.getAlto();

        int total = ancho * alto * 2;

        int inicio = (int) (Math.random() * total);

        for (int i = 0; i < total; i++) {

            int posicion = (inicio + i) % total;

            int x = (posicion / 2) % ancho;
            int y = (posicion / 2) / ancho;

            boolean horizontal = posicion % 2 == 0;

            if (oceano.posicionarBarco(barco, x, y, horizontal)) {

                if (posicionarBarcos(indice + 1)) {
                    return true;
                }

                oceano.desposicionarBarco(barco);
            }
        }

        return false;
    }

}
