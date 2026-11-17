
package uy.edu.ort.batallanaval.presentadores;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.context.annotation.SessionScope;
import jakarta.servlet.http.HttpSession;
import observador.Observable;
import observador.Observador;
import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Configuracion;
import uy.edu.ort.batallanaval.modelo.Fachada;
import uy.edu.ort.batallanaval.modelo.Tactica;
import uy.edu.ort.batallanaval.modelo.estados.EstadoCombate;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

@RestController
@SessionScope
public class PresentadorPrepararBatalla implements Observador {

    private final ConexionNavegador conexionNavegador;
    private final Fachada fachada;

    public PresentadorPrepararBatalla(Fachada fachada, ConexionNavegador conexionNavegador) {
        this.fachada = fachada;
        this.conexionNavegador = conexionNavegador;
    }

    private Batalla batalla;
    private Barco barcoSeleccionado;
    private boolean horizontal;

    // ENDPOINTS

    @PostMapping("/preparacion/iniciar")
    public Commands iniciarCU(
            @SessionAttribute(name = "lugarBatalla", required = false) String lugar) {

        if (batalla != null) {
            batalla.quitarObservador(this);
        }

        if (lugar == null) {
            batalla = null;
            barcoSeleccionado = null;

            return Commands.create(inicializarTablero(), mostrarConfiguracion(), tacticasDisponibles());
        }

        batalla = fachada.buscarBatalla(lugar);

        if (batalla != null) {
            seleccionarPrimerBarcoDisponible();
            horizontal = true;
        }

        if (batalla == null) {
            return Commands.create(mensaje("No se encontró la batalla"));
        }

        batalla.agregarObservador(this);

        Commands comandos = Commands.create(inicializarTablero(), barcosDisponibles(), estadoActual(),
                mostrarConfiguracion(), tacticasDisponibles(), mostrarLugar(batalla.getLugar()),
                leyendaPosicionamiento());

        comandos.getCommands().addAll(ComandosTablero.mostrarFlotaPropia(batalla.getFlotaHumana()).getCommands());

        return comandos;
    }

    @PostMapping("/preparacion/finalizar")
    public void finCU() {

        if (batalla != null) {
            batalla.quitarObservador(this);
            batalla = null;
        }

        barcoSeleccionado = null;
    }

    @PostMapping("/crearBatalla")
    public Commands crearBatalla(@RequestParam String lugar, @RequestParam int ancho, @RequestParam int alto,
            @RequestParam int portaaviones, @RequestParam int acorazados, @RequestParam int cruceros,
            @RequestParam int submarinos, @RequestParam int destructores, @RequestParam String tactica,
            HttpSession sesion) throws BatallaException {

        Configuracion configuracion = new Configuracion(fachada.getTiposDisponibles(), portaaviones, acorazados,
                cruceros, submarinos, destructores);
        Tactica tacticaElegida = fachada.crearTactica(tactica);

        if (batalla != null) {
            batalla.quitarObservador(this);
        }

        batalla = fachada.crearBatalla(lugar, ancho, alto, configuracion);
        batalla.agregarObservador(this);
        batalla.configurarTactica(tacticaElegida);
        sesion.setAttribute("lugarBatalla", batalla.getLugar());

        seleccionarPrimerBarcoDisponible();
        horizontal = true;

        return Commands.create(inicializarTablero(), barcosDisponibles(), estadoActual(), mostrarConfiguracion(),
                mostrarLugar(batalla.getLugar()),
                mensaje("Batalla creada: " + batalla.getLugar()), leyendaPosicionamiento());
    }

    @PostMapping("/seleccionarBarco")
    public Commands seleccionarBarco(@RequestParam int indice, @RequestParam boolean horizontal)
            throws BatallaException {

        if (batalla == null) {
            return Commands.create(mensaje("Primero creá una batalla"));
        }

        barcoSeleccionado = batalla.getFlotaHumana().obtenerBarco(indice);

        if (barcoSeleccionado == null) {
            return Commands.create(mensaje("No tienes barcos para seleccionar"));
        }

        this.horizontal = horizontal;

        return Commands.create(leyendaPosicionamiento());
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

        if (batalla.getFlotaHumana().estaPosicionada()) {
            return Commands.create(
                    mensaje("Ya posicionaste toda tu flota"));
        }

        if (barcoSeleccionado == null) {
            return Commands.create(
                    mensaje("Primero seleccioná un barco"));
        }

        Barco barcoAPosicionar = barcoSeleccionado;

        batalla.posicionarBarcoHumano(
                barcoAPosicionar,
                coordenadaHorizontal,
                coordenadaVertical,
                horizontal);

        Commands comandos = ComandosTablero.mostrarBarco(barcoAPosicionar);

        seleccionarPrimerBarcoDisponible();

        comandos.add(barcosDisponibles());
        comandos.add(leyendaPosicionamiento());
        comandos.add(mensaje("Barco posicionado correctamente"));

        return comandos;
    }

    @PostMapping("/clickEnAguasEnemigas")
    public Commands clickEnAguasEnemigas(
            @RequestParam int coordenadaVertical,
            @RequestParam int coordenadaHorizontal) {

        if (batalla == null) {
            return Commands.create(mensaje("Primero creá una batalla"));
        }

        return Commands.create(mensaje("No puedes posicionar barcos en el oceano enemigo"));

    }

    @PostMapping("/reiniciarPosiciones")
    public Commands reiniciarPosiciones() throws BatallaException {

        if (batalla == null) {
            return Commands.create(mensaje("Primero creá una batalla"));
        }

        batalla.reiniciarPosicionesHumanas();
        seleccionarPrimerBarcoDisponible();
        horizontal = true;

        return Commands.create(
                inicializarTablero(),
                barcosDisponibles(),
                estadoActual(),
                leyendaPosicionamiento(),
                mensaje("Posiciones reiniciadas"));
    }

    private Command mostrarLugar(String texto) {
        return new Command("mostrarLugarBatalla", texto);
    }

    private Command mensaje(String texto) {

        return new Command("mostrarMensaje", texto);
    }

    private Command barcosDisponibles() {

        List<String> disponibles = new ArrayList<>();

        for (Barco barco : batalla.getFlotaHumana().getBarcos()) {

            if (barco.estaPosicionado()) {
                disponibles.add(null);
            } else {
                disponibles.add(
                        barco.getTipo().getNombre()
                                + " (" + barco.getTamano() + " celdas)");
            }
        }

        return new Command("mostrarBarcosDisponibles", disponibles);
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

    private Command tacticasDisponibles() {
        return new Command(
                "tacticasDisponibles",
                fachada.getNombresTacticas());
    }

    private Command leyendaPosicionamiento() {

        String texto;

        if (batalla.getFlotaHumana().estaPosicionada()) {
            texto = "Batalla preparada";
        } else if (barcoSeleccionado != null) {
            String tipo = barcoSeleccionado.getTipo().getNombre();
            String orientacion = horizontal ? "horizontal" : "vertical";

            texto = "Posicione su " + tipo.toLowerCase()
                    + " en forma " + orientacion;
        } else {
            texto = "Seleccione un barco";
        }

        return new Command("mostrarLeyenda", texto);
    }

    private void seleccionarPrimerBarcoDisponible() {

        barcoSeleccionado = null;

        for (Barco barco : batalla.getFlotaHumana().getBarcos()) {
            if (!barco.estaPosicionado()) {
                barcoSeleccionado = barco;
                return;
            }
        }
    }

    @Override
    public void actualizar(Object evento, Observable origen) {

        if (evento.equals(Batalla.Eventos.cambioFlota)) {

            if (barcoSeleccionado == null || barcoSeleccionado.estaPosicionado()) {
                seleccionarPrimerBarcoDisponible();
            }

            Commands comandos = Commands.create(
                    inicializarTablero(),
                    barcosDisponibles(),
                    leyendaPosicionamiento());

            comandos.getCommands().addAll(
                    ComandosTablero.mostrarFlotaPropia(
                            batalla.getFlotaHumana()).getCommands());

            conexionNavegador.enviarJSON(comandos);
        } else if (evento.equals(Batalla.Eventos.cambioEstado)) {

            if (batalla.getEstado() instanceof EstadoCombate) {

                conexionNavegador.enviarJSON(
                        Commands.create(
                                new Command("irACombate", "")));
            }
        }
    }

}
