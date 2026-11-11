
package uy.edu.ort.batallanaval.presentadores;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.context.annotation.SessionScope;
import jakarta.servlet.http.HttpSession;

import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Configuracion;
import uy.edu.ort.batallanaval.modelo.Fachada;
import uy.edu.ort.batallanaval.modelo.Tactica;
import uy.edu.ort.batallanaval.modelo.TacticaCazaAtaque;
import uy.edu.ort.batallanaval.modelo.TacticaEspiral;
import uy.edu.ort.batallanaval.modelo.TacticaSecuencial;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

@RestController
@SessionScope
public class PresentadorPrepararBatalla {

    private final Fachada fachada;

    public PresentadorPrepararBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    private Batalla batalla;
    private Barco barcoSeleccionado;
    private boolean horizontal;

    // ENDPOINTS

    @PostMapping("/preparacion/iniciar")
    public Commands iniciarCU(
            @SessionAttribute(name = "lugarBatalla", required = false) String lugar) {

        if (lugar == null) {
            batalla = null;
            barcoSeleccionado = null;

            return Commands.create(inicializarTablero(), mostrarConfiguracion());
        }

        batalla = fachada.buscarBatalla(lugar);
        barcoSeleccionado = null;

        if (batalla == null) {
            return Commands.create(mensaje("No se encontró la batalla"));
        }

        Commands comandos = Commands.create(inicializarTablero(), barcosDisponibles(), estadoActual(),
                mostrarConfiguracion());

        comandos.getCommands().addAll(ComandosTablero.mostrarFlotaPropia(batalla.getFlotaHumana()).getCommands());

        return comandos;
    }

    @PostMapping("/crearBatalla")
    public Commands crearBatalla(@RequestParam String lugar, @RequestParam int ancho, @RequestParam int alto,
            @RequestParam int portaaviones, @RequestParam int acorazados, @RequestParam int cruceros,
            @RequestParam int submarinos, @RequestParam int destructores, @RequestParam String tactica,
            HttpSession sesion) throws BatallaException {

        Configuracion configuracion = new Configuracion(portaaviones, acorazados, cruceros, submarinos, destructores);
        Tactica tacticaElegida = crearTactica(tactica);       

        batalla = fachada.crearBatalla(lugar, ancho, alto, configuracion);
        batalla.configurarTactica(tacticaElegida);
        sesion.setAttribute("lugarBatalla", batalla.getLugar());

        barcoSeleccionado = null;
        horizontal = true;

        return Commands.create(inicializarTablero(), barcosDisponibles(), estadoActual(), mostrarConfiguracion(),
                mensaje("Batalla creada: " + batalla.getLugar()));
    }

    @PostMapping("/seleccionarBarco")
    public Commands seleccionarBarco(@RequestParam int indice, @RequestParam boolean horizontal)
            throws BatallaException {

        if (batalla == null) {
            return Commands.create(mensaje("Primero creá una batalla"));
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

        batalla.posicionarBarcoHumano(barcoSeleccionado, coordenadaHorizontal, coordenadaVertical, horizontal);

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

    private Command mostrarConfiguracion() {

        return new Command(
                "mostrarConfiguracion",
                batalla == null);
    }

    // Funciones auxiliares

    private Tactica crearTactica(String nombre) throws BatallaException {

        if (nombre == null) {
            throw new BatallaException("Debe seleccionar una táctica");
        }

        switch (nombre) {
            case "Secuencial":
                return new TacticaSecuencial();

            case "Espiral":
                return new TacticaEspiral();

            case "CazaAtaque":
                return new TacticaCazaAtaque();

            default:
                throw new BatallaException("La táctica seleccionada no existe");
        }
    }

}
