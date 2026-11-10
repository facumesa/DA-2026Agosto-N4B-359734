
package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPreparacion;
import uy.edu.ort.batallanaval.modelo.estados.EstadoBatalla;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPreparacion;

public class Batalla {

    private String lugar;
    private EstadoBatalla estado;
    private JugadorHumano humano;
    private JugadorMaquina maquina;

    public Batalla(String lugar, int ancho, int alto,
            Configuracion configuracion) throws BatallaException {

        this.lugar = lugar;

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

        return estado.posicionarBarcoHumano(
                barco, x, y, horizontal);
    }

    public void posicionarFlotaMaquina() throws BatallaException {

        estado.posicionarFlotaMaquina();
    }

    public void reiniciarPosicionesHumanas() throws BatallaException {

        estado.reiniciarPosicionesHumanas();
    }

    public void cambiarEstado(EstadoBatalla nuevoEstado) {
        
        estado = nuevoEstado;
    }

    public void iniciarCombate() throws BatallaException {

        estado.iniciarCombate();
    }

    public void librarBatalla() throws BatallaException {

        if (!getFlotaHumana().estaPosicionada()) {
            throw new BatallaException(
                    "Primero debés posicionar todos tus barcos"
            );
        }

    posicionarFlotaMaquina();
    iniciarCombate();
    }

    // OPERACIONES INTERNAS: EJECUTAN LA LOGICA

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
