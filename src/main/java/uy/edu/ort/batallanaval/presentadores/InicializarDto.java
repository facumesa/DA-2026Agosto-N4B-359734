
package uy.edu.ort.batallanaval.presentadores;

public class InicializarDto {

    private int numeroCeldasVerticales;
    private int numeroCeldasHorizontales;
    private String escuchadorOceanoPropio;
    private String escuchadorOceanoEnemigo;

    public InicializarDto(int numeroCeldasVerticales,
            int numeroCeldasHorizontales) {

        this(numeroCeldasVerticales, numeroCeldasHorizontales, null, null);
    }

    public InicializarDto(int numeroCeldasVerticales,
            int numeroCeldasHorizontales,
            String escuchadorOceanoPropio,
            String escuchadorOceanoEnemigo) {

        this.numeroCeldasVerticales = numeroCeldasVerticales;
        this.numeroCeldasHorizontales = numeroCeldasHorizontales;
        this.escuchadorOceanoPropio = escuchadorOceanoPropio;
        this.escuchadorOceanoEnemigo = escuchadorOceanoEnemigo;
    }

    public int getNumeroCeldasVerticales() {
        return numeroCeldasVerticales;
    }

    public void setNumeroCeldasVerticales(int numeroCeldasVerticales) {
        this.numeroCeldasVerticales = numeroCeldasVerticales;
    }

    public int getNumeroCeldasHorizontales() {
        return numeroCeldasHorizontales;
    }

    public void setNumeroCeldasHorizontales(int numeroCeldasHorizontales) {
        this.numeroCeldasHorizontales = numeroCeldasHorizontales;
    }

    public String getEscuchadorOceanoPropio() {
        return escuchadorOceanoPropio;
    }

    public void setEscuchadorOceanoPropio(String escuchadorOceanoPropio) {
        this.escuchadorOceanoPropio = escuchadorOceanoPropio;
    }

    public String getEscuchadorOceanoEnemigo() {
        return escuchadorOceanoEnemigo;
    }

    public void setEscuchadorOceanoEnemigo(String escuchadorOceanoEnemigo) {
        this.escuchadorOceanoEnemigo = escuchadorOceanoEnemigo;
    }
}
