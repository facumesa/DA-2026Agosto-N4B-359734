package uy.edu.ort.batallanaval.modelo;

public class DetalleConfiguracion {

    private Tipo tipo;
    private int cantidad;

    public DetalleConfiguracion(Tipo tipo, int cantidad) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo no puede ser nulo");
        }
        this.tipo = tipo;
        this.cantidad = cantidad;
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

}
