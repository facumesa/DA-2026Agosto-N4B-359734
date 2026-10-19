package uy.edu.ort.batallanaval.modelo;

public class Tipo {

    private String nombre;
    private int tamano;

    public Tipo(String nombre, int tamano) {
        this.nombre = nombre;
        this.tamano = tamano;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamano() {
        return tamano;
    }
}
