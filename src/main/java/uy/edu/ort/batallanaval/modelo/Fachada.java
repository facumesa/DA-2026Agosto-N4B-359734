package uy.edu.ort.batallanaval.modelo;

import java.util.List;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class Fachada {

    private static Fachada instancia;

    private SistemaBatallas sistemaBatallas = new SistemaBatallas();

    private Fachada() {
    }

    public static synchronized Fachada getInstancia() {

        if (instancia == null) {
            instancia = new Fachada();
        }

        return instancia;
    }

    public void crearBatalla(String lugar, int ancho, int alto,
                             Configuracion configuracion) throws BatallaException {

        sistemaBatallas.crearBatalla(lugar, ancho, alto, configuracion);
    }

    public Batalla buscarBatalla(String lugar) {
        return sistemaBatallas.buscarBatalla(lugar);
    }

    public List<Batalla> getBatallas() {
        return sistemaBatallas.getBatallas();
    }
}
