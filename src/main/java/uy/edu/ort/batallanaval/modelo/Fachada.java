package uy.edu.ort.batallanaval.modelo;
import observador.Observable;

import java.util.List;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class Fachada extends Observable{

    public enum Eventos {cambioListaBatallas}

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

    public Batalla crearBatalla(String lugar, int ancho, int alto,
            Configuracion configuracion) throws BatallaException {

        return sistemaBatallas.crearBatalla(lugar, ancho, alto, configuracion);
    }

    public Batalla buscarBatalla(String lugar) {
        return sistemaBatallas.buscarBatalla(lugar);
    }

    public List<Batalla> getBatallas() {
        return sistemaBatallas.getBatallas();
    }

    public int cantidadBatallas() {
        return sistemaBatallas.cantidadBatallas();
    }

    public int cantidadGanadas() {
        return sistemaBatallas.cantidadGanadas();
    }

    public int cantidadPerdidas() {
        return sistemaBatallas.cantidadPerdidas();
    }

    public double porcentajeExito() {
        return sistemaBatallas.porcentajeExito();
    }

    public List<String> getNombresTacticas() {
        return sistemaBatallas.getNombresTacticas();
    }

    public Tactica crearTactica(String nombre) throws BatallaException {
        return sistemaBatallas.crearTactica(nombre);
    }

    public void registrarTactica(Tactica tactica) throws BatallaException {
        sistemaBatallas.registrarTactica(tactica);
    }

    public void registrarTipo(Tipo tipo) throws BatallaException {
        sistemaBatallas.registrarTipo(tipo);
    }

    public Tipo buscarTipo(String nombre) {
        return sistemaBatallas.buscarTipo(nombre);
    }

    public List<Tipo> getTiposDisponibles() {
        return sistemaBatallas.getTiposDisponibles();
    }

}
