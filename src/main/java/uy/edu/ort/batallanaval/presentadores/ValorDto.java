
package uy.edu.ort.batallanaval.presentadores;

public class ValorDto {

    private int coordenadaVertical;
    private int coordenadaHorizontal;
    private String valor;

    public ValorDto(int coordenadaVertical,
            int coordenadaHorizontal, String valor) {

        this.coordenadaVertical = coordenadaVertical;
        this.coordenadaHorizontal = coordenadaHorizontal;
        this.valor = valor;
    }

    public int getCoordenadaVertical() {
        return coordenadaVertical;
    }

    public void setCoordenadaVertical(int coordenadaVertical) {
        this.coordenadaVertical = coordenadaVertical;
    }

    public int getCoordenadaHorizontal() {
        return coordenadaHorizontal;
    }

    public void setCoordenadaHorizontal(int coordenadaHorizontal) {
        this.coordenadaHorizontal = coordenadaHorizontal;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
}
