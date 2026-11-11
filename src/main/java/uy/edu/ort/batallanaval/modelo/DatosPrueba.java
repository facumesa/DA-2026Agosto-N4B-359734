
package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class DatosPrueba {

    public static void cargar() {

        Fachada fachada = Fachada.getInstancia();

        try {

            // BATALLA 1: EN PREPARACION

            Configuracion configuracion1 = new Configuracion(
                    0, 1, 1, 0, 0
            );

            fachada.crearBatalla(
                    "Atlantico",
                    8,
                    8,
                    configuracion1
            );


            // BATALLA 2: EN COMBATE

            Configuracion configuracion2 = new Configuracion(
                    0, 1, 1, 0, 0
            );

            Batalla pacifico = fachada.crearBatalla(
                    "Pacifico",
                    8,
                    8,
                    configuracion2
            );

            pacifico.posicionarBarcoHumano(
                    pacifico.getFlotaHumana().obtenerBarco(0),
                    0, 0, true
            );

            pacifico.posicionarBarcoHumano(
                    pacifico.getFlotaHumana().obtenerBarco(1),
                    0, 3, true
            );

            pacifico.librarBatalla();

        } catch (BatallaException e) {
            System.out.println("Error de datos: " + e.getMessage());
        }
    }


    public static void test() {

        Fachada fachada = Fachada.getInstancia();

        System.out.println("=== BATALLAS CARGADAS ===");

        System.out.println("Cantidad de batallas: "
                + fachada.getBatallas().size());

        for (Batalla batalla : fachada.getBatallas()) {

            System.out.println(
                    batalla.getLugar() + " - " +
                    batalla.getEstado().getClass().getSimpleName()
            );
        }

    }
}
