package uy.edu.ort.batallanaval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import uy.edu.ort.batallanaval.modelo.*;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class FabricaFlotasTest {

    @Test
    void probarCreacionFlotas() throws BatallaException {

        Configuracion configuracion = new Configuracion();

        configuracion.agregarDetalle(
            new DetalleConfiguracion(new Tipo("Crucero", 3), 2)
        );

        configuracion.agregarDetalle(
            new DetalleConfiguracion(new Tipo("Destructor", 1), 1)
        );

        Flota flota1 = FabricaFlotas.crearFlota(configuracion);
        Flota flota2 = FabricaFlotas.crearFlota(configuracion);

        assertEquals(3, flota1.cantidadBarcos());
        assertEquals(3, flota2.cantidadBarcos());

        assertEquals(7, flota1.getTamanoTotal());
        assertEquals(7, flota2.getTamanoTotal());

        // Son flotas independientes.
        assertNotSame(flota1, flota2);
    }
}
