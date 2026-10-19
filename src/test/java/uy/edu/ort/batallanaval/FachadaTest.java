package uy.edu.ort.batallanaval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import uy.edu.ort.batallanaval.modelo.*;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class FachadaTest {

    @Test
    void probarInstanciaUnica() {

        Fachada fachada1 = Fachada.getInstancia();
        Fachada fachada2 = Fachada.getInstancia();

        assertSame(fachada1, fachada2);
    }

    @Test
    void probarCreacionDesdeFachada() throws BatallaException {

        Fachada fachada = Fachada.getInstancia();

        Configuracion configuracion = new Configuracion();

        configuracion.agregarDetalle(
            new DetalleConfiguracion(
                new Tipo("Crucero", 3), 2
            )
        );

        fachada.crearBatalla(
            "PruebaFachada", 8, 8, configuracion
        );

        Batalla batalla = fachada.buscarBatalla("PruebaFachada");

        assertNotNull(batalla);
        assertEquals("PruebaFachada", batalla.getLugar());
        assertEquals(2, batalla.getFlotaHumana().cantidadBarcos());
    }
}
