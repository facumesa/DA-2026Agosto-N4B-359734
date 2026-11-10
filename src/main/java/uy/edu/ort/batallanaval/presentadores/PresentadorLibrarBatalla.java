
package uy.edu.ort.batallanaval.presentadores;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.context.annotation.SessionScope;

import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.Fachada;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

@RestController
@SessionScope
public class PresentadorLibrarBatalla {

    private final Fachada fachada;
    private Batalla batalla;

    public PresentadorLibrarBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/combate/iniciar")
    public Commands iniciarCU(
            @SessionAttribute(name = "lugarBatalla", required = false) String lugar) throws BatallaException {

        if (lugar == null) {
            throw new BatallaException("No hay una batalla seleccionada");
        }

        batalla = fachada.buscarBatalla(lugar);

        if (batalla == null) {
            throw new BatallaException("No se encontró la batalla");
        }

        Commands comandos = Commands.create(
                inicializarTablero(),
                estadoActual(batalla));

        comandos.getCommands().addAll(
                ComandosTablero.mostrarFlotaPropia(
                        batalla.getFlotaHumana()).getCommands());

        return comandos;
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla(
            @SessionAttribute(name = "lugarBatalla", required = false) String lugar) throws BatallaException {

        if (lugar == null) {
            return Commands.create(mensaje("Primero creá una batalla"));
        }

        Batalla batalla = fachada.buscarBatalla(lugar);

        if (batalla == null) {
            return Commands.create(mensaje("No se encontró la batalla"));
        }

        batalla.librarBatalla();

        return Commands.create(
                navegar("/combate.html"));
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

    private Command inicializarTablero() {
        return new Command(
                "inicializar",
                new InicializarDto(
                        batalla.getOceanoHumano().getAlto(),
                        batalla.getOceanoHumano().getAncho(),
                        "/clickEnAguasPropias",
                        "/clickEnAguasEnemigas"));
    }

    private Command navegar(String url) {
        return new Command("navegar", url);
    }
}
