package uy.edu.ort.batallanaval.presentadores;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.context.annotation.SessionScope;

import observador.Observable;
import observador.Observador;
import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Disparo;
import uy.edu.ort.batallanaval.modelo.Fachada;
import uy.edu.ort.batallanaval.modelo.ResultadoDisparo;
import uy.edu.ort.batallanaval.modelo.Ronda;
import uy.edu.ort.batallanaval.modelo.estados.EstadoGanada;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPerdida;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

@RestController
@SessionScope
public class PresentadorLibrarBatalla implements Observador {

    private final Fachada fachada;
    private Batalla batalla;
    private ConexionNavegador conexionNavegador;

    public PresentadorLibrarBatalla(Fachada fachada, ConexionNavegador conexionNavegador) {
        this.fachada = fachada;
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/combate/iniciar")
    public Commands iniciarCU(
            @SessionAttribute(name = "lugarBatalla", required = false) String lugar) throws BatallaException {

        if (batalla != null) {
            batalla.quitarObservador(this);
        }

        if (lugar == null) {
            throw new BatallaException("No hay una batalla seleccionada");
        }

        batalla = fachada.buscarBatalla(lugar);

        if (batalla == null) {
            throw new BatallaException("No se encontró la batalla");
        }

        batalla.agregarObservador(this);

        Commands comandos = actualizarCombate();

        comandos.add(mensaje(""));

        return comandos;
    }

    @PostMapping("/combate/finalizar")
    public void finCU() {

        if (batalla != null) {
            batalla.quitarObservador(this);
            batalla = null;
        }
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla(
            @SessionAttribute(name = "lugarBatalla", required = false) String lugar) throws BatallaException {

        if (lugar == null) {
            return Commands.create(
                    mensaje("Primero creá una batalla"));
        }

        Batalla batalla = fachada.buscarBatalla(lugar);

        if (batalla == null) {
            return Commands.create(
                    mensaje("No se encontró la batalla"));
        }

        batalla.librarBatalla();

        return Commands.create(
                navegar("/combate.html"));
    }

    @PostMapping("/combate/clickEnAguasEnemigas")
    public Commands clickEnAguasEnemigas(
            @RequestParam int coordenadaVertical,
            @RequestParam int coordenadaHorizontal,
            @SessionAttribute(name = "lugarBatalla", required = false) String lugar) throws BatallaException {

        if (lugar == null) {
            return Commands.create(
                    mensaje("No hay una batalla seleccionada"));
        }

        Batalla batalla = fachada.buscarBatalla(lugar);

        if (batalla == null) {
            return Commands.create(
                    mensaje("No se encontró la batalla"));
        }

        Ronda ronda = batalla.jugarRonda(
                coordenadaHorizontal,
                coordenadaVertical);

        Commands comandos = Commands.create();

        comandos.add(new Command("mostrarMensaje", ""));

        agregarDisparosRonda(comandos, ronda);

        if (batalla.revelarFlotaEnemiga()) {
            comandos.getCommands().addAll(ComandosTablero.mostrarFlotaEnemiga(batalla.getFlotaMaquina()).getCommands());
        }

        comandos.add(estadoActual(batalla));

        comandos.add(bajasEnemigas(batalla));

        comandos.add(mostrarDetalleRonda(mensajeRonda(ronda, batalla)));

        return comandos;
    }

    @PostMapping("/combate/clickEnAguasPropias")
    public Commands clickEnAguasPropias(
            @RequestParam int coordenadaVertical,
            @RequestParam int coordenadaHorizontal) {

        return Commands.create(
                mensaje("No puede disparar en aguas propias"));
    }

    // COMANDOS

    private Command mensaje(String texto) {
        return new Command("mostrarMensaje", texto);
    }

    private Command estadoActual(Batalla batalla) {
        return new Command(
                "estadoActual",
                batalla.getEstado().getClass().getSimpleName());
    }

    private Command bajasEnemigas(Batalla batalla) {

        List<Integer> bajas = batalla.getTamanosBajasEnemigas();

        String texto = "";

        for (Integer tamano : bajas) {
            if (!texto.isEmpty()) {
                texto += " ";
            }

            texto += "{" + tamano + "}";
        }

        if (texto.isEmpty()) {
            texto = "Ninguna";
        }

        return new Command("bajasEnemigas", texto);
    }

    private Command inicializarTablero() {
        return new Command(
                "inicializar",
                new InicializarDto(
                        batalla.getOceanoHumano().getAlto(),
                        batalla.getOceanoHumano().getAncho(),
                        "/combate/clickEnAguasPropias",
                        "/combate/clickEnAguasEnemigas"));
    }

    private Command navegar(String url) {
        return new Command("navegar", url);
    }

    private Command mostrarLugar(String texto) {
        return new Command("mostrarLugarBatalla", texto);
    }

    private Command mostrarDisparo(Disparo disparo, String comando) {

        String valor;

        if (disparo.getResultado() == ResultadoDisparo.AGUA) {
            valor = "agua";
        } else {
            valor = "impacto";
        }

        return new Command(
                comando,
                new ValorDto(
                        disparo.getY(),
                        disparo.getX(),
                        valor));
    }

    private Command mostrarDetalleRonda(String texto) {
        return new Command("mostrarDetalleRonda", texto);
    }

    private void agregarDisparosRonda(Commands comandos, Ronda ronda) {

        comandos.add(mostrarDisparo(
                ronda.getDisparoHumano(),
                "mostrarAguasEnemigas"));

        if (ronda.getDisparoMaquina() != null) {
            comandos.add(mostrarDisparo(
                    ronda.getDisparoMaquina(),
                    "mostrarAguasPropias"));
        }
    }

    // MENSAJES

    private String describirDisparo(Disparo disparo) {

        if (disparo.getResultado() == ResultadoDisparo.AGUA) {
            return "Agua";
        }

        if (disparo.getResultado() == ResultadoDisparo.IMPACTO) {
            return "Impacto";
        }

        if (disparo.getResultado() == ResultadoDisparo.HUNDIDO) {
            return "¡Barco hundido!";
        }

        return disparo.getResultado().toString();
    }

    private String mensajeRonda(Ronda ronda, Batalla batalla) {

        String texto = "Ronda " + ronda.getNumero()
                + " | Tu disparo: "
                + describirDisparo(ronda.getDisparoHumano());

        if (ronda.getDisparoMaquina() != null) {
            texto += " | Disparo máquina: "
                    + describirDisparo(ronda.getDisparoMaquina());
        }

        if (batalla.getEstado() instanceof EstadoGanada) {
            texto += " | ¡GANASTE LA BATALLA!";
        }

        if (batalla.getEstado() instanceof EstadoPerdida) {
            texto += " | ¡PERDISTE LA BATALLA!";
        }

        return texto;
    }

    private Commands actualizarCombate() throws BatallaException {

        Commands comandos = Commands.create(
                inicializarTablero(),
                estadoActual(batalla),
                mostrarLugar(batalla.getLugar()),
                bajasEnemigas(batalla));

        comandos.getCommands().addAll(
                ComandosTablero.mostrarFlotaPropia(
                        batalla.getFlotaHumana()).getCommands());

        if (batalla.revelarFlotaEnemiga()) {
            comandos.getCommands().addAll(
                    ComandosTablero.mostrarFlotaEnemiga(
                            batalla.getFlotaMaquina()).getCommands());
        }

        for (Ronda ronda : batalla.getRondas()) {
            agregarDisparosRonda(comandos, ronda);
        }

        if (batalla.getCantidadRondas() == 0) {
            comandos.add(
                    mostrarDetalleRonda("Todavía no se realizaron disparos"));
        } else {
            Ronda ultima = batalla.getRondas().get(
                    batalla.getCantidadRondas() - 1);

            comandos.add(
                    mostrarDetalleRonda(mensajeRonda(ultima, batalla)));
        }

        return comandos;
    }

    @Override
    public void actualizar(Object evento, Observable origen) {

        if (origen == batalla &&
                (evento.equals(Batalla.Eventos.nuevaRonda)
                        || evento.equals(Batalla.Eventos.cambioEstado))) {
            try {
                conexionNavegador.enviarJSON(actualizarCombate());
            } catch (BatallaException e) {
                conexionNavegador.enviarJSON(Commands.create(mensaje(e.getMessage())));
            }
        }
    }
}
