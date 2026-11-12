
package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.estados.EstadoCombate;
import uy.edu.ort.batallanaval.modelo.estados.EstadoGanada;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPerdida;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class DatosPrueba {

        public static void cargar() {

                Fachada fachada = Fachada.getInstancia();

                try {
                        // PRECARGA DE TACTICAS

                        fachada.registrarTactica(new TacticaSecuencial());
                        fachada.registrarTactica(new TacticaEspiral());
                        fachada.registrarTactica(new TacticaCazaAtaque());

                        // PRECARGA DE TIPOS DE BARCOS

                        fachada.registrarTipo(new Tipo("Portaaviones", 5));
                        fachada.registrarTipo(new Tipo("Acorazado", 4));
                        fachada.registrarTipo(new Tipo("Crucero", 3));
                        fachada.registrarTipo(new Tipo("Submarino", 2));
                        fachada.registrarTipo(new Tipo("Destructor", 1));

                        // BATALLA 1: EN PREPARACION

                        fachada.crearBatalla(
                                        "Atlantico", 8, 8,
                                        new Configuracion(fachada.getTiposDisponibles(), 0, 1, 1, 0, 0));

                        // BATALLA 2: EN COMBATE

                        crearBatallaEnCombate(fachada, "Pacifico");

                        // BATALLA 3: GANADA

                        Batalla indico = crearBatallaEnCombate(
                                        fachada, "Indico");

                        jugarHastaGanar(indico);

                        // BATALLA 4: PERDIDA

                        Batalla caribe = crearBatallaEnCombate(
                                        fachada, "Caribe");

                        jugarHastaPerder(caribe);

                } catch (BatallaException e) {
                        System.out.println(
                                        "Error de datos: " + e.getMessage());
                }
        }

        private static Batalla crearBatallaEnCombate(
                        Fachada fachada, String lugar)
                        throws BatallaException {

                Batalla batalla = fachada.crearBatalla(
                                lugar, 8, 8,
                                new Configuracion(fachada.getTiposDisponibles(), 0, 1, 1, 0, 0));

                batalla.posicionarBarcoHumano(
                                batalla.getFlotaHumana().obtenerBarco(0),
                                0, 0, true);

                batalla.posicionarBarcoHumano(
                                batalla.getFlotaHumana().obtenerBarco(1),
                                0, 3, true);

                batalla.librarBatalla();

                return batalla;
        }

        private static void jugarHastaGanar(Batalla batalla)
                        throws BatallaException {

                // En datos de prueba conocemos las posiciones
                // para generar una victoria de manera controlada.

                for (Barco barco : batalla.getFlotaMaquina().getBarcos()) {

                        for (Celda celda : barco.getCeldas()) {

                                if (batalla.getEstado() instanceof EstadoCombate) {
                                        batalla.jugarRonda(
                                                        celda.getX(),
                                                        celda.getY());
                                }
                        }
                }

                if (!(batalla.getEstado() instanceof EstadoGanada)) {
                        throw new BatallaException(
                                        "No se pudo precargar la batalla ganada");
                }
        }

        private static void jugarHastaPerder(Batalla batalla)
                        throws BatallaException {

                Oceano oceano = batalla.getOceanoMaquina();

                // El humano dispara solamente a agua.
                // La máquina, con Secuencial, continúa atacando
                // hasta hundir toda la flota humana.

                for (int y = 0; y < oceano.getAlto(); y++) {

                        for (int x = 0; x < oceano.getAncho(); x++) {

                                if (!(batalla.getEstado() instanceof EstadoCombate)) {
                                        break;
                                }

                                Celda celda = oceano.obtenerCelda(x, y);

                                if (!celda.estaOcupada()
                                                && !celda.fueDisparada()) {

                                        batalla.jugarRonda(x, y);
                                }
                        }

                        if (!(batalla.getEstado() instanceof EstadoCombate)) {
                                break;
                        }
                }

                if (!(batalla.getEstado() instanceof EstadoPerdida)) {
                        throw new BatallaException(
                                        "No se pudo precargar la batalla perdida");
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
                                                        + " - Rondas: "
                                                        + batalla.getCantidadRondas());
                }

                System.out.println("=== TIPOS DE BARCOS ===");

                for (Tipo tipo : fachada.getTiposDisponibles()) {
                        System.out.println(
                                        tipo.getNombre() + " - Tamaño: " + tipo.getTamano());
                }

        }
}
