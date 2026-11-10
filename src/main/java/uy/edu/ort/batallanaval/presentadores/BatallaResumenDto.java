
package uy.edu.ort.batallanaval.presentadores;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.batallanaval.modelo.Batalla;

public class BatallaResumenDto {

    private String lugar;
    private int ancho;
    private int alto;
    private String estado;
    private int partesSanasPropias;
    private int tamanoTotalPropio;
    private int partesSanasEnemigas;
    private int tamanoTotalEnemigo;

    public BatallaResumenDto(Batalla batalla) {
        this.lugar = batalla.getLugar();
        this.ancho = batalla.getOceanoHumano().getAncho();
        this.alto = batalla.getOceanoHumano().getAlto();

        this.estado = batalla.getEstado().getClass().getSimpleName();

        this.partesSanasPropias =
                batalla.getFlotaHumana().getPartesSanas();

        this.tamanoTotalPropio =
                batalla.getFlotaHumana().getTamanoTotal();

        this.partesSanasEnemigas =
                batalla.getFlotaMaquina().getPartesSanas();

        this.tamanoTotalEnemigo =
                batalla.getFlotaMaquina().getTamanoTotal();
    }

    public static List<BatallaResumenDto> listaDtos(
            List<Batalla> batallas) {

        List<BatallaResumenDto> resultado = new ArrayList<>();

        for (Batalla batalla : batallas) {
            resultado.add(new BatallaResumenDto(batalla));
        }

        return resultado;
    }

    public String getLugar() {
        return lugar;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public String getEstado() {
        return estado;
    }

    public int getPartesSanasPropias() {
        return partesSanasPropias;
    }

    public int getTamanoTotalPropio() {
        return tamanoTotalPropio;
    }

    public int getPartesSanasEnemigas() {
        return partesSanasEnemigas;
    }

    public int getTamanoTotalEnemigo() {
        return tamanoTotalEnemigo;
    }
}
