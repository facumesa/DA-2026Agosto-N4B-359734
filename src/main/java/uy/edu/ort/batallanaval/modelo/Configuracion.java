package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class Configuracion {

    private List<DetalleConfiguracion> detalles;

    public Configuracion() {
        detalles = new ArrayList<>();
    }

    public void agregarDetalle(DetalleConfiguracion nuevoDetalle) throws BatallaException {

        if (nuevoDetalle == null || nuevoDetalle.getTipo() == null) {
            throw new BatallaException("El detalle o tipo de barco no puede ser nulo");
        }

        if (!nuevoDetalle.cantidadValida()) {
            throw new BatallaException("La cantidad de barcos debe estar entre 0 y 6");
        }

        for (DetalleConfiguracion detalle : detalles) {

            if (detalle.getTipo().getNombre().equalsIgnoreCase(nuevoDetalle.getTipo().getNombre())) {
                throw new BatallaException("Ya existe un detalle para ese tipo de barco");
            }
        }

        detalles.add(nuevoDetalle);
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
