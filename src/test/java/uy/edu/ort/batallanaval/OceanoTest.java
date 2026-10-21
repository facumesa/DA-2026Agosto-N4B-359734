package uy.edu.ort.batallanaval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import uy.edu.ort.batallanaval.modelo.*;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class OceanoTest {

    @Test
    void probarPosicionamiento() throws BatallaException {

        Oceano oceano = new Oceano(8, 8);

        Tipo crucero = new Tipo("Crucero", 3);

        Barco barco1 = new Barco(crucero);
        Barco barco2 = new Barco(crucero);

        // Colocamos el primer barco horizontalmente.
        boolean resultado1 = oceano.posicionarBarco(
                barco1, 2, 4, true);

        assertTrue(resultado1);

        // Intentamos colocar otro justo al lado.
        boolean resultado2 = oceano.posicionarBarco(
                barco2, 2, 5, true);

        assertFalse(resultado2);

        // Ahora lo colocamos lejos del primero.
        boolean resultado3 = oceano.posicionarBarco(
                barco2, 2, 0, true);

        assertTrue(resultado3);

        // Comprobamos que ambos quedaron posicionados.
        assertTrue(barco1.estaPosicionado());
        assertTrue(barco2.estaPosicionado());
    }

    @Test
    void probarFueraDelOceano() throws BatallaException {

        Oceano oceano = new Oceano(8, 8);
        Barco barco = new Barco(new Tipo("Crucero", 3));

        assertFalse(oceano.posicionarBarco(barco, 7, 3, true));
    }

    @Test
    void probarSuperposicion() throws BatallaException {

        Oceano oceano = new Oceano(8, 8);
        Tipo tipo = new Tipo("Crucero", 3);

        oceano.posicionarBarco(new Barco(tipo), 2, 4, true);

        assertFalse(oceano.posicionarBarco(
                new Barco(tipo), 3, 4, true));
    }

    @Test
    void probarContactoDiagonal() throws BatallaException {

        Oceano oceano = new Oceano(8, 8);

        oceano.posicionarBarco(
                new Barco(new Tipo("Destructor", 1)), 2, 2, true);

        assertFalse(oceano.posicionarBarco(
                new Barco(new Tipo("Destructor", 1)), 3, 3, true));
    }

    @Test
    void probarDisparos() throws BatallaException {

        Oceano oceano = new Oceano(8, 8);

        Tipo crucero = new Tipo("Crucero", 3);
        Barco barco = new Barco(crucero);

        oceano.posicionarBarco(barco, 2, 4, true);

        // Disparo al agua.
        assertEquals(
                ResultadoDisparo.AGUA,
                oceano.recibirDisparo(0, 0));

        // Primer impacto.
        assertEquals(
                ResultadoDisparo.IMPACTO,
                oceano.recibirDisparo(2, 4));

        // Segundo impacto.
        assertEquals(
                ResultadoDisparo.IMPACTO,
                oceano.recibirDisparo(3, 4));

        // Último impacto: barco hundido.
        assertEquals(
                ResultadoDisparo.HUNDIDO,
                oceano.recibirDisparo(4, 4));

        assertTrue(barco.estaHundido());

        // No podemos repetir un disparo.
        assertEquals(
                ResultadoDisparo.YA_DISPARADA,
                oceano.recibirDisparo(4, 4));

        // Coordenadas inválidas.
        assertEquals(
                ResultadoDisparo.FUERA_DEL_OCEANO,
                oceano.recibirDisparo(10, 10));
    }

}
