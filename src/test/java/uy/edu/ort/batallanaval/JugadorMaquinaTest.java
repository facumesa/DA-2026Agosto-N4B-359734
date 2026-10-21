package uy.edu.ort.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Flota;
import uy.edu.ort.batallanaval.modelo.JugadorMaquina;
import uy.edu.ort.batallanaval.modelo.Oceano;
import uy.edu.ort.batallanaval.modelo.Tipo;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class JugadorMaquinaTest {
    @Test
    void probarPosicionamientoVariosBarcos() throws BatallaException {

        Oceano oceano = new Oceano(10, 10);
        Flota flota = new Flota();

        Tipo destructor = new Tipo("Destructor", 2);
        Tipo crucero = new Tipo("Crucero", 3);
        Tipo acorazado = new Tipo("Acorazado", 4);

        flota.agregarBarco(new Barco(acorazado));
        flota.agregarBarco(new Barco(crucero));
        flota.agregarBarco(new Barco(crucero));
        flota.agregarBarco(new Barco(destructor));
        flota.agregarBarco(new Barco(destructor));

        JugadorMaquina maquina = new JugadorMaquina(oceano, flota);

        assertTrue(maquina.posicionarFlota());

        for (Barco barco : flota.getBarcos()) {
            assertTrue(barco.estaPosicionado());
        }
    }

    @Test
    void probarBacktrackingMaquina() throws BatallaException {

        Oceano oceano = new Oceano(8, 8);
        Flota flota = new Flota();

        Tipo crucero = new Tipo("Crucero", 3);
        Tipo destructor = new Tipo("Destructor", 2);

        flota.agregarBarco(new Barco(crucero));
        flota.agregarBarco(new Barco(crucero));
        flota.agregarBarco(new Barco(destructor));
        flota.agregarBarco(new Barco(destructor));

        JugadorMaquina maquina = new JugadorMaquina(oceano, flota);

        boolean resultado = maquina.posicionarFlota();

        assertTrue(resultado);

        int partesOcupadas = 0;

        for (Barco barco : flota.getBarcos()) {
            assertTrue(barco.estaPosicionado());
            partesOcupadas += barco.getTamano();
        }

        int celdasOcupadas = 0;

        for (int y = 0; y < oceano.getAlto(); y++) {
            for (int x = 0; x < oceano.getAncho(); x++) {

                if (oceano.obtenerCelda(x, y).estaOcupada()) {
                    celdasOcupadas++;
                }
            }
        }

        assertEquals(partesOcupadas, celdasOcupadas);
        assertEquals(10, celdasOcupadas);
    }

    @Test
    void probarNoPosicionarFlotaDosVeces() throws BatallaException {

        Oceano oceano = new Oceano(8, 8);
        Flota flota = new Flota();

        flota.agregarBarco(new Barco(new Tipo("Crucero", 3)));

        JugadorMaquina maquina = new JugadorMaquina(oceano, flota);

        assertTrue(maquina.posicionarFlota());

        // No debe volver a posicionar los mismos barcos.
        assertFalse(maquina.posicionarFlota());

        // El barco original debe seguir colocado.
        assertTrue(flota.getBarcos().get(0).estaPosicionado());
    }

}
