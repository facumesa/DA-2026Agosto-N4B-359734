package uy.edu.ort.batallanaval.modelo;

public abstract class Tactica {

    public abstract Celda elegirCelda(Oceano oceano);

    public void registrarResultado(Disparo disparo) {}

}