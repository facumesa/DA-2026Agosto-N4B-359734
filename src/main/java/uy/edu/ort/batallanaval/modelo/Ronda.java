package uy.edu.ort.batallanaval.modelo;

public class Ronda {

    private int numero;
    private Disparo disparoHumano;
    private Disparo disparoMaquina;

    public Ronda(int numero, Disparo disparoHumano) {
        this.numero = numero;
        this.disparoHumano = disparoHumano;
    }

    public void registrarDisparoMaquina(Disparo disparoMaquina) {
        this.disparoMaquina = disparoMaquina;
    }

    public int getNumero() {
        return numero;
    }

    public Disparo getDisparoHumano() {
        return disparoHumano;
    }

    public Disparo getDisparoMaquina() {
        return disparoMaquina;
    }
}
