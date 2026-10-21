package uy.edu.ort.batallanaval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import uy.edu.ort.batallanaval.modelo.*;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class FlotaTest {

    @Test
    void probarIntegridadYHundimiento() throws BatallaException {

        Oceano oceano = new Oceano(8, 8);

        Barco crucero = new Barco(new Tipo("Crucero", 3));
        Barco destructor = new Barco(new Tipo("Destructor", 1));

        Flota flota = new Flota();
        flota.agregarBarco(crucero);
        flota.agregarBarco(destructor);

        oceano.posicionarBarco(crucero, 0, 0, true);
        oceano.posicionarBarco(destructor, 5, 5, true);

        assertEquals(4, flota.getTamanoTotal());
        assertEquals(4, flota.getPartesSanas());
        assertFalse(flota.estaHundida());

        // Hundimos el crucero.
        oceano.recibirDisparo(0, 0);
        oceano.recibirDisparo(1, 0);
        oceano.recibirDisparo(2, 0);

        assertTrue(crucero.estaHundido());
        assertFalse(flota.estaHundida());
        assertEquals(1, flota.getPartesSanas());

        // Hundimos el destructor.
        oceano.recibirDisparo(5, 5);

        assertTrue(flota.estaHundida());
        assertEquals(0, flota.getPartesSanas());
    }
}
