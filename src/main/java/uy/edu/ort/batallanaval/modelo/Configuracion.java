package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class Configuracion {

    private List<DetalleConfiguracion> detalles;

    public Configuracion() {
        detalles = new ArrayList<>();
    }

    public Configuracion(
            List<Tipo> tipos,
            int portaaviones,
            int acorazados,
            int cruceros,
            int submarinos,
            int destructores) throws BatallaException {

        this();

        agregarDetalle(new DetalleConfiguracion(
                buscarTipo(tipos, "Portaaviones"), portaaviones));

        agregarDetalle(new DetalleConfiguracion(
                buscarTipo(tipos, "Acorazado"), acorazados));

        agregarDetalle(new DetalleConfiguracion(
                buscarTipo(tipos, "Crucero"), cruceros));

        agregarDetalle(new DetalleConfiguracion(
                buscarTipo(tipos, "Submarino"), submarinos));

        agregarDetalle(new DetalleConfiguracion(
                buscarTipo(tipos, "Destructor"), destructores));
    }

    private Tipo buscarTipo(List<Tipo> tipos, String nombre)
            throws BatallaException {

        if (tipos == null) {
            throw new BatallaException("No hay tipos de barcos disponibles");
        }

        for (Tipo tipo : tipos) {
            if (tipo != null &&
                    tipo.getNombre().equalsIgnoreCase(nombre)) {
                return tipo;
            }
        }

        throw new BatallaException(
                "No se encontró el tipo de barco: " + nombre);
    }

    public void agregarDetalle(DetalleConfiguracion detalle)
            throws BatallaException {

        if (detalle == null) {
            throw new BatallaException(
                    "El detalle de configuración no puede ser nulo");
        }

        for (DetalleConfiguracion existente : detalles) {

            if (existente.getTipo().getNombre()
                    .equalsIgnoreCase(detalle.getTipo().getNombre())) {

                throw new BatallaException(
                        "El tipo de barco ya existe en la configuración");
            }
        }

        detalles.add(detalle);
    }

    public int getCantidadBarcos() {

        int total = 0;

        for (DetalleConfiguracion detalle : detalles) {
            total += detalle.getCantidad();
        }

        return total;
    }

    public int getCeldasOcupadas() {

        int total = 0;

        for (DetalleConfiguracion detalle : detalles) {
            total += detalle.getCeldasOcupadas();
        }

        return total;
    }

    public boolean cantidadesValidas() {

        for (DetalleConfiguracion detalle : detalles) {

            if (!detalle.cantidadValida()) {
                return false;
            }
        }

        return true;
    }

    public boolean tieneBarcos() {
        return getCantidadBarcos() > 0;
    }

    public boolean densidadValida(int ancho, int alto) {

        int celdasOceano = ancho * alto;
        int celdasFlota = getCeldasOcupadas();

        return celdasFlota * 4 < celdasOceano;
    }

    public void validar(int ancho, int alto) throws BatallaException {

        if (ancho < 6 || ancho > 12) {
            throw new BatallaException("La cantidad de celdas horizontales debe estar entre 6 y 12");
        }

        if (alto < 6 || alto > 12) {
            throw new BatallaException("La cantidad de celdas verticales debe estar entre 6 y 12");
        }

        if (!cantidadesValidas()) {
            throw new BatallaException("Las cantidades de barcos deben estar entre 0 y 6");
        }

        if (!tieneBarcos()) {
            throw new BatallaException("Debe seleccionar al menos un barco");
        }

        if (!densidadValida(ancho, alto)) {
            throw new BatallaException("La flota debe ocupar menos del 25% del océano");
        }
    }

    public List<DetalleConfiguracion> getDetalles() {
        return new ArrayList<>(detalles);
    }

}
