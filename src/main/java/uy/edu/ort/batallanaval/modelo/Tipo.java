package uy.edu.ort.batallanaval.modelo;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class Tipo {

    private String nombre;
    private int tamano;

    public Tipo(String nombre, int tamano) throws BatallaException {
        this.nombre = nombre;
        this.tamano = tamano;

        validar();
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamano() {
        return tamano;
    }

    public void validar() throws BatallaException {

    if (nombre == null || nombre.isBlank()) {
        throw new BatallaException(
            "El tipo de barco debe tener un nombre"
        );
    }

    if (tamano <= 0) {
        throw new BatallaException(
            "El tamaño del barco debe ser mayor a cero"
        );
    }
}
}
