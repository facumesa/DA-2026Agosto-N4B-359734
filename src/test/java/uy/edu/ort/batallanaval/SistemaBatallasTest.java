package uy.edu.ort.batallanaval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import uy.edu.ort.batallanaval.modelo.*;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class SistemaBatallasTest {

    private Configuracion crearConfiguracion() throws BatallaException {

        Configuracion config = new Configuracion();

        config.agregarDetalle(
            new DetalleConfiguracion(new Tipo("Crucero", 3), 2)
        );

        return config;
    }

    @Test
    void probarCrearBatalla() throws BatallaException {

        SistemaBatallas sistema = new SistemaBatallas();

        sistema.crearBatalla(
            "Atlantico", 8, 8, crearConfiguracion()
        );

        assertEquals(1, sistema.getBatallas().size());

        Batalla batalla = sistema.buscarBatalla("Atlantico");

        assertNotNull(batalla);
        assertEquals("Atlantico", batalla.getLugar());
    }

    @Test
    void probarLugarRepetido() throws BatallaException {

        SistemaBatallas sistema = new SistemaBatallas();

        sistema.crearBatalla(
            "Atlantico", 8, 8, crearConfiguracion()
        );

        assertThrows(BatallaException.class, () -> {

            sistema.crearBatalla(
                "Atlantico", 8, 8, crearConfiguracion()
            );

        });

        assertEquals(1, sistema.getBatallas().size());
    }

    @Test
    void probarLugarAleatorio() throws BatallaException {

        SistemaBatallas sistema = new SistemaBatallas();

        sistema.crearBatalla(
            "", 8, 8, crearConfiguracion()
        );

        Batalla batalla = sistema.getBatallas().get(0);

        assertTrue(batalla.getLugar().matches("[A-Z]{6}"));
    }
}
