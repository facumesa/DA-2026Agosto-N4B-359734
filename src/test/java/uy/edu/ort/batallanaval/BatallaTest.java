
package uy.edu.ort.batallanaval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import uy.edu.ort.batallanaval.modelo.*;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPreparacion;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class BatallaTest {

    @Test
    void probarCreacionBatalla() throws BatallaException {

        Configuracion configuracion = new Configuracion();

        configuracion.agregarDetalle(
                new DetalleConfiguracion(new Tipo("Crucero", 3), 2));

        Batalla batalla = new Batalla(
                "Bahia del Trueno", 8, 8, configuracion);

        // Verificar datos de la batalla
        assertEquals("Bahia del Trueno", batalla.getLugar());

        assertInstanceOf(EstadoPreparacion.class, batalla.getEstado());

        // Verificar dimensiones de los oceanos
        assertEquals(8, batalla.getOceanoHumano().getAncho());
        assertEquals(8, batalla.getOceanoMaquina().getAlto());

        // Verificar que se crearon las flotas
        assertEquals(2, batalla.getFlotaHumana().cantidadBarcos());
        assertEquals(2, batalla.getFlotaMaquina().cantidadBarcos());

        // Dos cruceros de tamaño 3 = 6 celdas
        assertEquals(6, batalla.getFlotaHumana().getTamanoTotal());
        assertEquals(6, batalla.getFlotaMaquina().getTamanoTotal());

        // Verificar que existen los jugadores
        assertNotNull(batalla.getHumano());
        assertNotNull(batalla.getMaquina());

        // Verificar que cada jugador conoce su oceano
        assertSame(
                batalla.getHumano().getOceano(),
                batalla.getOceanoHumano());

        assertSame(
                batalla.getMaquina().getOceano(),
                batalla.getOceanoMaquina());

        // Comprobar que las flotas son objetos independientes
        assertNotSame(
                batalla.getFlotaHumana(),
                batalla.getFlotaMaquina());
    }

    @Test
    void probarPosicionamientoHumano() throws BatallaException {

        Configuracion configuracion = new Configuracion();

        configuracion.agregarDetalle(
                new DetalleConfiguracion(
                        new Tipo("Crucero", 3), 2));

        Batalla batalla = new Batalla(
                "Atlantico", 8, 8, configuracion);

        Barco barco = batalla.getFlotaHumana()
                .getBarcos().get(0);

        boolean colocado = batalla.posicionarBarcoHumano(
                barco, 2, 3, true);

        assertTrue(colocado);
        assertTrue(barco.estaPosicionado());

        assertSame(
                barco,
                batalla.getOceanoHumano()
                        .obtenerCelda(2, 3).getBarco());
    }

    @Test
    void probarPosicionamientoFlotaMaquina() throws BatallaException {

        Configuracion configuracion = new Configuracion();

        configuracion.agregarDetalle(
                new DetalleConfiguracion(
                        new Tipo("Crucero", 3), 2));

        Batalla batalla = new Batalla(
                "Atlantico", 8, 8, configuracion);

        batalla.posicionarFlotaMaquina();

        for (Barco barco : batalla.getFlotaMaquina().getBarcos()) {
            assertTrue(barco.estaPosicionado());
        }

        for (Barco barco : batalla.getFlotaHumana().getBarcos()) {
            assertFalse(barco.estaPosicionado());
        }
    }

}
