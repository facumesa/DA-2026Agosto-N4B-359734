
package uy.edu.ort.batallanaval.presentadores;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Configuracion;
import uy.edu.ort.batallanaval.modelo.DetalleConfiguracion;
import uy.edu.ort.batallanaval.modelo.Fachada;
import uy.edu.ort.batallanaval.modelo.Tipo;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

@RestController
@SessionScope
public class PresentadorBatalla {

    private final Fachada fachada;

    public PresentadorBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    private Batalla batalla;
    private Barco barcoSeleccionado;
    private boolean horizontal;

    // ENDPOINTS

    @PostMapping("/inicializarVista")
    public Commands inicializarVista() {

        return Commands.create(inicializarTablero());
    }

    @PostMapping("/crearBatalla")
    public Commands crearBatalla(
            @RequestParam String lugar,
            @RequestParam int ancho,
            @RequestParam int alto,
            @RequestParam int portaaviones,
            @RequestParam int acorazados,
            @RequestParam int cruceros,
            @RequestParam int submarinos,
            @RequestParam int destructores)
            throws BatallaException {

        Configuracion configuracion = new Configuracion();

        configuracion.agregarDetalle(
                new DetalleConfiguracion(
                        new Tipo("Portaaviones", 5), portaaviones));

        configuracion.agregarDetalle(
                new DetalleConfiguracion(
                        new Tipo("Acorazado", 4), acorazados));

        configuracion.agregarDetalle(
                new DetalleConfiguracion(
                        new Tipo("Crucero", 3), cruceros));

        configuracion.agregarDetalle(
                new DetalleConfiguracion(
                        new Tipo("Submarino", 2), submarinos));

        configuracion.agregarDetalle(
                new DetalleConfiguracion(
                        new Tipo("Destructor", 1), destructores));

        fachada.crearBatalla(lugar, ancho, alto, configuracion);

        batalla = fachada.buscarBatalla(lugar);

        barcoSeleccionado = null;
        horizontal = true;

        return Commands.create(
                inicializarTablero(),
                barcosDisponibles(),
                estadoActual(),
                mensaje("Batalla creada: " + batalla.getLugar()));
    }

    @PostMapping("/seleccionarBarco")
    public Commands seleccionarBarco(
            @RequestParam int indice,
            @RequestParam boolean horizontal)
            throws BatallaException {

        if (batalla == null) {
            return Commands.create(
                    mensaje("Primero creá una batalla"));
        }

        barcoSeleccionado = batalla.getFlotaHumana().obtenerBarco(indice);

        this.horizontal = horizontal;

        return Commands.create(
                mensaje("Barco seleccionado. Hacé clic en aguas propias."));
    }

    @PostMapping("/clickEnAguasPropias")
    public Commands clickEnAguasPropias(
            @RequestParam int coordenadaVertical,
            @RequestParam int coordenadaHorizontal)
            throws BatallaException {

        if (batalla == null) {
            return Commands.create(
                    mensaje("Primero creá una batalla"));
        }

        if (barcoSeleccionado == null) {
            return Commands.create(
                    mensaje("Primero seleccioná un barco"));
        }

        batalla.posicionarBarcoHumano(
                barcoSeleccionado,
                coordenadaHorizontal,
                coordenadaVertical,
                horizontal);

        Commands comandos = ComandosTablero.mostrarBarco(barcoSeleccionado);

        barcoSeleccionado = null;

        comandos.add(barcosDisponibles());
        comandos.add(mensaje("Barco posicionado correctamente"));

        return comandos;
    }

    @PostMapping("/clickEnAguasEnemigas")
    public Commands clickEnAguasEnemigas(
            @RequestParam int coordenadaVertical,
            @RequestParam int coordenadaHorizontal) {

        return Commands.create();
    }

    @PostMapping("/reiniciarPosiciones")
    public Commands reiniciarPosiciones() throws BatallaException {

        if (batalla == null) {
            return Commands.create(mensaje("Primero creá una batalla"));
        }

        batalla.reiniciarPosicionesHumanas();
        barcoSeleccionado = null;
        horizontal = true;

        return Commands.create(
                inicializarTablero(),
                barcosDisponibles(),
                estadoActual(),
                mensaje("Posiciones reiniciadas"));
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() throws BatallaException {

        if (batalla == null) {
            return Commands.create(mensaje("Primero creá una batalla"));
        }

        batalla.librarBatalla();

        return Commands.create(
                estadoActual(),
                mensaje("La máquina posicionó su flota. ¡Comenzó el combate!"));
    }

    private Command mensaje(String texto) {

        return new Command("mostrarMensaje", texto);
    }

    private Command barcosDisponibles() {
        return new Command(
                "mostrarBarcosDisponibles",
                batalla.getFlotaHumana().getBarcosDisponibles());
    }

    private Command inicializarTablero() {

        int alto = 8;
        int ancho = 8;

        if (batalla != null) {
            alto = batalla.getOceanoHumano().getAlto();
            ancho = batalla.getOceanoHumano().getAncho();
        }

        return new Command(
                "inicializar",
                new InicializarDto(
                        alto,
                        ancho,
                        "/clickEnAguasPropias",
                        "/clickEnAguasEnemigas"));
    }

    private Command estadoActual() {

        return new Command(
                "estadoActual",
                batalla.getEstado().getClass().getSimpleName());
    }
}
