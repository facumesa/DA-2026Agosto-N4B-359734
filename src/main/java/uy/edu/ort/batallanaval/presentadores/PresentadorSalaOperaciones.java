
package uy.edu.ort.batallanaval.presentadores;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import jakarta.servlet.http.HttpSession;
import observador.Observable;
import observador.Observador;

import org.springframework.web.bind.annotation.RequestParam;

import uy.edu.ort.batallanaval.modelo.Batalla;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPreparacion;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

import uy.edu.ort.batallanaval.modelo.Fachada;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@SessionScope
@RequestMapping("/sala")
public class PresentadorSalaOperaciones implements Observador {

    private final Fachada fachada;
    private ConexionNavegador conexionNavegador;

    public PresentadorSalaOperaciones(Fachada fachada, ConexionNavegador conexionNavegador) {
        this.fachada = fachada;
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/iniciar")
    public Commands iniciarCU() {
        fachada.agregarObservador(this);
        return Commands.create(
                listaBatallas(),
                cantidadBatallas(),
                cantidadGanadas(),
                cantidadPerdidas(),
                porcentajeExito());
    }

    @PostMapping("/finalizar")
    public void finCU() {
        fachada.quitarObservador(this);
    }

    @PostMapping("/entrar")
    public Commands entrar(
            @RequestParam String lugar,
            HttpSession sesion) throws BatallaException {

        Batalla batalla = fachada.buscarBatalla(lugar);

        if (batalla == null) {
            throw new BatallaException("No se encontró la batalla");
        }

        sesion.setAttribute("lugarBatalla", batalla.getLugar());

        if (batalla.getEstado() instanceof EstadoPreparacion) {
            return Commands.create(navegar("/batalla.html"));
        }

        return Commands.create(navegar("/combate.html"));
    }

    @PostMapping("/nueva")
    public Commands nuevaBatalla(HttpSession sesion) {

        sesion.removeAttribute("lugarBatalla");

        return Commands.create(
                navegar("/batalla.html"));
    }

    // COMANDOS

    private Command listaBatallas() {

        return new Command(
                "listaBatallas",
                BatallaResumenDto.listaDtos(fachada.getBatallas()));
    }

    private Command mensaje(String texto) {
        return new Command("mostrarMensaje", texto);
    }

    private Command navegar(String url) {
        return new Command("navegar", url);
    }

    private Command cantidadBatallas() {
        return new Command(
                "cantidadBatallas",
                fachada.cantidadBatallas());
    }

    private Command cantidadGanadas() {
        return new Command(
                "cantidadGanadas",
                fachada.cantidadGanadas());
    }

    private Command cantidadPerdidas() {
        return new Command(
                "cantidadPerdidas",
                fachada.cantidadPerdidas());
    }

    private Command porcentajeExito() {
        return new Command(
                "porcentajeExito",
                fachada.porcentajeExito());
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Fachada.Eventos.cambioListaBatallas)) {
            conexionNavegador.enviarJSON(Commands.create(
                    listaBatallas(),
                    cantidadBatallas(),
                    cantidadGanadas(),
                    cantidadPerdidas(),
                    porcentajeExito()));
        }
    }

}
