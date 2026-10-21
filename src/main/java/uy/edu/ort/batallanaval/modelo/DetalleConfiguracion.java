package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class DetalleConfiguracion {

    private Tipo tipo;
    private int cantidad;

    public DetalleConfiguracion(Tipo tipo, int cantidad)
            throws BatallaException {

        this.tipo = tipo;
        this.cantidad = cantidad;

        validar();
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCeldasOcupadas() {
        return tipo.getTamano() * cantidad;
    }

    public boolean cantidadValida() {
        return cantidad >= 0 && cantidad <= 6;
    }

    public void validar() throws BatallaException {

        if (tipo == null) {
            throw new BatallaException("El tipo de barco no puede ser nulo");
        }

        tipo.validar();

        if (!cantidadValida()) {
            throw new BatallaException(
                    "La cantidad de barcos debe estar entre 0 y 6");
        }
    }

}
