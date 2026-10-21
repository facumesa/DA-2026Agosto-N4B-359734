package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class Batalla {

    private String lugar;
    private EstadoBatalla estado;

    private JugadorHumano humano;
    private JugadorMaquina maquina;

    public Batalla(String lugar, int ancho, int alto,
            Configuracion configuracion) throws BatallaException {

        this.lugar = lugar;
        this.estado = EstadoBatalla.EN_PREPARACION;

        validar(ancho, alto, configuracion);

        Oceano oceanoHumano = new Oceano(ancho, alto);
        Oceano oceanoMaquina = new Oceano(ancho, alto);

        Flota flotaHumana = FabricaFlotas.crearFlota(configuracion);
        Flota flotaMaquina = FabricaFlotas.crearFlota(configuracion);

        humano = new JugadorHumano(oceanoHumano, flotaHumana);
        maquina = new JugadorMaquina(oceanoMaquina, flotaMaquina);
    }

    public boolean posicionarBarcoHumano(
            Barco barco, int x, int y, boolean horizontal)
            throws BatallaException {

        if (estado != EstadoBatalla.EN_PREPARACION) {
            throw new BatallaException(
                    "La batalla no está en preparación");
        }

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

    public void posicionarFlotaMaquina() throws BatallaException {

        if (estado != EstadoBatalla.EN_PREPARACION) {
            throw new BatallaException(
                    "La batalla no está en preparación");
        }

        if (!maquina.posicionarFlota()) {
            throw new BatallaException(
                    "No se pudo posicionar toda la flota de la máquina");
        }
    }

    public void reiniciarPosicionesHumanas() throws BatallaException {

        if (estado != EstadoBatalla.EN_PREPARACION) {
            throw new BatallaException(
                    "Solo se pueden reiniciar posiciones durante la preparación");
        }

        for (Barco barco : humano.getFlota().getBarcos()) {
            if (barco.estaPosicionado()) {
                humano.getOceano().desposicionarBarco(barco);
            }
        }
    }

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
