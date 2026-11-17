package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class Oceano {

    private int ancho;
    private int alto;
    private Celda[][] celdas;

    public Oceano(int ancho, int alto) throws BatallaException {
        this.ancho = ancho;
        this.alto = alto;

        validar();

        this.celdas = new Celda[alto][ancho];

        for (int y = 0; y < alto; y++) {
            for (int x = 0; x < ancho; x++) {
                celdas[y][x] = new Celda(x, y);
            }
        }
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public Celda obtenerCelda(int x, int y) {
        if (x < 0 || x >= ancho || y < 0 || y >= alto) {
            return null;
        }

        return celdas[y][x];
    }

    public boolean puedePosicionar(Barco barco, int x, int y, boolean horizontal) {

        if (barco == null || barco.estaPosicionado()) {
            return false;
        }

        for (int i = 0; i < barco.getTamano(); i++) {

            int columna = x;
            int fila = y;

            if (horizontal) {
                columna = x + i;
            } else {
                fila = y + i;
            }

            if (!posicionDisponible(columna, fila)) {
                return false;
            }
        }

        return true;
    }

    private boolean posicionDisponible(int x, int y) {

        Celda celda = obtenerCelda(x, y);

        if (celda == null) {
            return false;
        }

        return vecinosLibres(x, y);
    }

    private boolean vecinosLibres(int x, int y) {

        for (int fila = y - 1; fila <= y + 1; fila++) {

            for (int columna = x - 1; columna <= x + 1; columna++) {

                Celda vecina = obtenerCelda(columna, fila);

                if (vecina != null && vecina.estaOcupada()) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean posicionarBarco(Barco barco, int x, int y, boolean horizontal) {

        if (!puedePosicionar(barco, x, y, horizontal)) {
            return false;
        }

        for (int i = 0; i < barco.getTamano(); i++) {

            int columna = x;
            int fila = y;

            if (horizontal) {
                columna = x + i;
            } else {
                fila = y + i;
            }

            Celda celda = obtenerCelda(columna, fila);

            celda.ocupar(barco);
            barco.agregarCelda(celda);
        }

        return true;
    }

    public ResultadoDisparo recibirDisparo(int x, int y) {

        Celda celda = obtenerCelda(x, y);

        if (celda == null) {
            return ResultadoDisparo.FUERA_DEL_OCEANO;
        }

        if (celda.fueDisparada()) {
            return ResultadoDisparo.YA_DISPARADA;
        }

        celda.registrarDisparo();

        if (!celda.estaOcupada()) {
            return ResultadoDisparo.AGUA;
        }

        Barco barco = celda.getBarco();

        if (barco.estaHundido()) {
            return ResultadoDisparo.HUNDIDO;
        }

        return ResultadoDisparo.IMPACTO;
    }

    public Disparo realizarDisparo(int x, int y) throws BatallaException {

        Celda celda = obtenerCelda(x, y);

        if (celda == null) {
            throw new BatallaException("El disparo está fuera del océano");
        }

        if (celda.fueDisparada()) {
            throw new BatallaException("Ya se disparó a esa celda");
        }

        ResultadoDisparo resultado = recibirDisparo(x, y);

        return new Disparo(celda, resultado);
    }

    public void desposicionarBarco(Barco barco) {
        barco.desposicionar();
    }

    public void validar() throws BatallaException {

        if (ancho < 6 || ancho > 12) {
            throw new BatallaException(
                    "El ancho del océano debe estar entre 6 y 12");
        }

        if (alto < 6 || alto > 12) {
            throw new BatallaException(
                    "El alto del océano debe estar entre 6 y 12");
        }
    }

}
