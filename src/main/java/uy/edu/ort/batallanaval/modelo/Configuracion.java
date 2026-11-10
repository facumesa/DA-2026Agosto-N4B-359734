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
            int portaaviones,
            int acorazados,
            int cruceros,
            int submarinos,
            int destructores) throws BatallaException {

        this();

        agregarDetalle(new DetalleConfiguracion(
                new Tipo("Portaaviones", 5), portaaviones));

        agregarDetalle(new DetalleConfiguracion(
                new Tipo("Acorazado", 4), acorazados));

        agregarDetalle(new DetalleConfiguracion(
                new Tipo("Crucero", 3), cruceros));

        agregarDetalle(new DetalleConfiguracion(
                new Tipo("Submarino", 2), submarinos));

        agregarDetalle(new DetalleConfiguracion(
                new Tipo("Destructor", 1), destructores));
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
