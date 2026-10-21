package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class JugadorMaquina extends Jugador {

    public JugadorMaquina(Oceano oceano, Flota flota) throws BatallaException {
        super(oceano, flota);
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

        // Caso base: ya posicionamos todos los barcos
        if (indice == barcos.size()) {
            return true;
        }

        Barco barco = barcos.get(indice);
        Oceano oceano = getOceano();

        int ancho = oceano.getAncho();
        int alto = oceano.getAlto();

        int total = ancho * alto * 2;

        // Punto de partida aleatorio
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
