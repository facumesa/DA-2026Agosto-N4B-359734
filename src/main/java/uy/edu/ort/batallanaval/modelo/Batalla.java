
package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPreparacion;
import uy.edu.ort.batallanaval.modelo.estados.EstadoBatalla;
import uy.edu.ort.batallanaval.modelo.estados.EstadoGanada;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPerdida;

import java.util.ArrayList;
import java.util.List;

import observador.Observable;

public class Batalla extends Observable {

    public enum Eventos {
        cambioFlota, cambioEstado, nuevaRonda
    }

    private String lugar;
    private EstadoBatalla estado;
    private JugadorHumano humano;
    private JugadorMaquina maquina;
    private List<Ronda> rondas;

    public Batalla(String lugar, int ancho, int alto,
            Configuracion configuracion) throws BatallaException {

        this.lugar = lugar;
        this.rondas = new ArrayList<>();

        validar(ancho, alto, configuracion);

        Oceano oceanoHumano = new Oceano(ancho, alto);
        Oceano oceanoMaquina = new Oceano(ancho, alto);

        Flota flotaHumana = FabricaFlotas.crearFlota(configuracion);
        Flota flotaMaquina = FabricaFlotas.crearFlota(configuracion);

        humano = new JugadorHumano(oceanoHumano, flotaHumana);
        maquina = new JugadorMaquina(oceanoMaquina, flotaMaquina);

        estado = new EstadoPreparacion(this);
    }

    // OPERACIONES PUBLICAS: DELEGAN EN EL ESTADO

    public boolean posicionarBarcoHumano(
            Barco barco, int x, int y, boolean horizontal)
            throws BatallaException {

        boolean respuesta = estado.posicionarBarcoHumano(barco, x, y, horizontal);

        Fachada.getInstancia().notificar(Fachada.Eventos.cambioListaBatallas);

        return respuesta;
    }

    public void posicionarFlotaMaquina() throws BatallaException {

        estado.posicionarFlotaMaquina();
    }

    public void reiniciarPosicionesHumanas() throws BatallaException {

        estado.reiniciarPosicionesHumanas();
        Fachada.getInstancia().notificar(Fachada.Eventos.cambioListaBatallas);
    }

    public void cambiarEstado(EstadoBatalla nuevoEstado) {

        estado = nuevoEstado;
        Fachada.getInstancia().notificar(Fachada.Eventos.cambioListaBatallas);
        notificar(Eventos.cambioEstado);
    }

    public void iniciarCombate() throws BatallaException {

        estado.iniciarCombate();
    }

    public synchronized Ronda jugarRonda(int x, int y)
            throws BatallaException {

        Ronda ronda = estado.jugarRonda(x, y);

        Fachada.getInstancia().notificar(Fachada.Eventos.cambioListaBatallas);

        return ronda;
    }

    public boolean revelarFlotaEnemiga() throws BatallaException {
        return estado.revelarFlotaEnemiga();
    }

    // FIN OPERACIONES QUE DELEGAN EN EL ESTADO

    public void librarBatalla() throws BatallaException {

        if (!getFlotaHumana().estaPosicionada()) {
            throw new BatallaException(
                    "Primero debés posicionar todos tus barcos");
        }

        posicionarFlotaMaquina();
        iniciarCombate();
    }

    public List<Integer> getTamanosBajasEnemigas() {

        List<Integer> tamanos = new ArrayList<>();

        for (Ronda ronda : rondas) {

            Disparo disparo = ronda.getDisparoHumano();

            if (disparo.getResultado() == ResultadoDisparo.HUNDIDO) {

                Barco barco = disparo.getCelda().getBarco();

                tamanos.add(barco.getTamano());
            }
        }

        return tamanos;
    }

    public void agregarRonda(Ronda ronda) throws BatallaException {
        if (ronda == null) {
            throw new BatallaException("La ronda no puede ser nula");
        }

        if (ronda.getNumero() != rondas.size() + 1) {
            throw new BatallaException("El número de ronda no es válido");
        }

        rondas.add(ronda);
    }

    public void configurarTactica(Tactica tactica) throws BatallaException {
        maquina.setTactica(tactica);
    }

    public List<Ronda> getRondas() {
        return new ArrayList<>(rondas);
    }

    public int getCantidadRondas() {
        return rondas.size();
    }

    public boolean estaGanada() {
        return estado.estaGanada();
    }

    public boolean estaPerdida() {
        return estado.estaPerdida();
    }

    // OPERACIONES INTERNAS: EJECUTAN LA LOGICA

    public Ronda ejecutarRondaCombate(int x, int y)
            throws BatallaException {

        Oceano oceanoMaquina = maquina.getOceano();
        Oceano oceanoHumano = humano.getOceano();

        Celda objetivoHumano = oceanoMaquina.obtenerCelda(x, y);

        if (objetivoHumano == null) {
            throw new BatallaException("El disparo está fuera del océano");
        }

        if (objetivoHumano.fueDisparada()) {
            throw new BatallaException("Ya se disparó a esa celda");
        }

        Disparo disparoHumano = humano.disparar(oceanoMaquina, objetivoHumano);

        Ronda ronda = new Ronda(rondas.size() + 1, disparoHumano);

        if (maquina.getFlota().estaHundida()) {

            agregarRonda(ronda);
            cambiarEstado(new EstadoGanada(this));

            return ronda;
        }

        Celda objetivoMaquina = maquina.elegirCeldaParaDisparar(oceanoHumano);

        if (objetivoMaquina == null) {
            throw new BatallaException(
                    "La máquina no tiene celdas disponibles");
        }

        Disparo disparoMaquina = maquina.disparar(oceanoHumano, objetivoMaquina);

        ronda.registrarDisparoMaquina(disparoMaquina);

        agregarRonda(ronda);

        if (humano.getFlota().estaHundida()) {
            cambiarEstado(new EstadoPerdida(this));
        }

        notificar(Eventos.nuevaRonda);

        return ronda;
    }

    public boolean ejecutarPosicionarBarcoHumano(
            Barco barco, int x, int y, boolean horizontal)
            throws BatallaException {

        if (barco == null || !humano.getFlota().contieneBarco(barco)) {
            throw new BatallaException(
                    "El barco no pertenece a la flota humana");
        }

        if (barco.estaPosicionado()) {
            throw new BatallaException(
                    "El barco ya está posicionado");
        }

        boolean colocado = humano.getOceano()
                .posicionarBarco(barco, x, y, horizontal);

        if (!colocado) {
            throw new BatallaException(
                    "No se puede posicionar el barco en esa ubicación");
        }

        notificar(Eventos.cambioFlota);

        return true;
    }

    public void ejecutarPosicionarFlotaMaquina()
            throws BatallaException {

        if (!maquina.posicionarFlota()) {
            throw new BatallaException(
                    "No se pudo posicionar toda la flota de la máquina");
        }
    }

    public void ejecutarReinicioPosicionesHumanas()
            throws BatallaException {

        for (Barco barco : humano.getFlota().getBarcos()) {
            if (barco.estaPosicionado()) {
                humano.getOceano().desposicionarBarco(barco);
            }
        }
        notificar(Eventos.cambioFlota);
    }

    // GETTERS

    public String getLugar() {
        return lugar;
    }

    public EstadoBatalla getEstado() {
        return estado;
    }

    public JugadorHumano getHumano() {
        return humano;
    }

    public JugadorMaquina getMaquina() {
        return maquina;
    }

    public Oceano getOceanoHumano() {
        return humano.getOceano();
    }

    public Oceano getOceanoMaquina() {
        return maquina.getOceano();
    }

    public Flota getFlotaHumana() {
        return humano.getFlota();
    }

    public Flota getFlotaMaquina() {
        return maquina.getFlota();
    }

    // VALIDACIONES

    public void validar(int ancho, int alto,
            Configuracion configuracion)
            throws BatallaException {

        if (lugar == null || lugar.isBlank()) {
            throw new BatallaException(
                    "La batalla debe tener un lugar");
        }

        if (configuracion == null) {
            throw new BatallaException(
                    "La batalla debe tener una configuración");
        }

        configuracion.validar(ancho, alto);
    }
}
