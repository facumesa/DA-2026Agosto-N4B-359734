package uy.edu.ort.batallanaval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import uy.edu.ort.batallanaval.modelo.*;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class ConfiguracionTest {

    @Test
    void probarConfiguracionValida() throws BatallaException {

        Configuracion config = new Configuracion();

        config.agregarDetalle(
                new DetalleConfiguracion(new Tipo("Crucero", 3), 2));

        config.validar(8, 8);

        assertEquals(2, config.getCantidadBarcos());
    }

    @Test
    void probarTipoRepetido() throws BatallaException {

        Configuracion config = new Configuracion();

        config.agregarDetalle(
                new DetalleConfiguracion(new Tipo("Crucero", 3), 2));

        assertThrows(BatallaException.class, () -> {
            config.agregarDetalle(
                    new DetalleConfiguracion(new Tipo("Crucero", 3), 4));
        });

        assertEquals(2, config.getCantidadBarcos());
    }

}
