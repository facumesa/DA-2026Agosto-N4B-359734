package uy.edu.ort.batallanaval.modelo;

public abstract class Tactica {

    public abstract Celda elegirCelda(Oceano oceano);

    public abstract String getNombre();

    public abstract Tactica crearNueva();

    public void registrarResultado(Disparo disparo) {}

}