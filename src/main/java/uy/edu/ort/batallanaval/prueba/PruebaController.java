
package uy.edu.ort.batallanaval.prueba;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import uy.edu.ort.batallanaval.modelo.*;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

@RestController
@RequestMapping("/prueba")
public class PruebaController {

    private Batalla batalla;

    @PostMapping("/iniciar")
    public void iniciar(
            @RequestParam int ancho,
            @RequestParam int alto,
            @RequestParam int portaaviones,
            @RequestParam int acorazados,
            @RequestParam int cruceros,
            @RequestParam int submarinos,
            @RequestParam int destructores) {

        try {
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

            Batalla nuevaBatalla = new Batalla(
                    "Batalla de prueba",
                    ancho,
                    alto,
                    configuracion);

            batalla = nuevaBatalla;

        } catch (BatallaException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PostMapping("/reiniciar-humano")
    public void reiniciarHumano() {

        comprobarBatalla();

        try {
            batalla.reiniciarPosicionesHumanas();
        } catch (BatallaException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @GetMapping("/estado")
    public Map<String, Object> estado() {

        comprobarBatalla();

        Map<String, Object> respuesta = new HashMap<>();

        Oceano oceanoHumano = batalla.getOceanoHumano();
        Oceano oceanoMaquina = batalla.getOceanoMaquina();

        int ancho = oceanoHumano.getAncho();
        int alto = oceanoHumano.getAlto();

        boolean[][] celdas = new boolean[alto][ancho];
        boolean[][] celdasMaquina = new boolean[alto][ancho];

        for (int y = 0; y < alto; y++) {
            for (int x = 0; x < ancho; x++) {

                celdas[y][x] = oceanoHumano.obtenerCelda(x, y).estaOcupada();

                celdasMaquina[y][x] = oceanoMaquina.obtenerCelda(x, y).estaOcupada();
            }
        }

        List<Map<String, Object>> barcos = new ArrayList<>();

        for (Barco barco : batalla.getFlotaHumana().getBarcos()) {

            Map<String, Object> datos = new HashMap<>();

            datos.put("nombre", barco.getTipo().getNombre());
            datos.put("tamano", barco.getTamano());
            datos.put("posicionado", barco.estaPosicionado());

            barcos.add(datos);
        }

        respuesta.put("ancho", ancho);
        respuesta.put("alto", alto);
        respuesta.put("celdas", celdas);
        respuesta.put("celdasMaquina", celdasMaquina);
        respuesta.put("barcos", barcos);
        respuesta.put("estado",
        batalla.getEstado().getClass().getSimpleName());

        return respuesta;
    }

    @PostMapping("/posicionar")
    public void posicionar(
            @RequestParam int indice,
            @RequestParam int x,
            @RequestParam int y,
            @RequestParam boolean horizontal) {

        comprobarBatalla();

        List<Barco> barcos = batalla.getFlotaHumana().getBarcos();

        if (indice < 0 || indice >= barcos.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Barco inexistente");
        }

        try {
            batalla.posicionarBarcoHumano(
                    barcos.get(indice), x, y, horizontal);

        } catch (BatallaException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PostMapping("/posicionar-maquina")
    public void posicionarMaquina() {

        comprobarBatalla();

        try {
            batalla.posicionarFlotaMaquina();

        } catch (BatallaException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    private void comprobarBatalla() {

        if (batalla == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Primero hay que crear una batalla");
        }
    }

    @PostMapping("/iniciar-combate")
    public ResponseEntity<String> iniciarCombate() {

        if (batalla == null) {
            return ResponseEntity.badRequest()
                    .body("Primero debe crear una batalla");
        }

        try {
            batalla.iniciarCombate();

            return ResponseEntity.ok(
                    "¡El combate ha comenzado!");

        } catch (BatallaException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}
