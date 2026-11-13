package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.batallanaval.modelo.estados.EstadoGanada;
import uy.edu.ort.batallanaval.modelo.estados.EstadoPerdida;
import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class SistemaBatallas {

    private List<Batalla> batallas = new ArrayList<>();
    private List<Tactica> tacticasDisponibles = new ArrayList<>();
    private List<Tipo> tiposDisponibles = new ArrayList<>();

    public Batalla crearBatalla(String lugar, int ancho, int alto,
            Configuracion configuracion) throws BatallaException {

        if (lugar == null || lugar.isBlank()) {
            lugar = generarLugarAleatorio();
        }

        if (buscarBatalla(lugar) != null) {
            throw new BatallaException(
                    "No se puede librar más de una batalla en el mismo lugar, cambie de nombre");
        }

        Batalla batalla = new Batalla(lugar, ancho, alto, configuracion);

        batallas.add(batalla);

        Fachada.getInstancia().notificar(Fachada.Eventos.cambioListaBatallas);

        return batalla;
    }

    public Batalla buscarBatalla(String lugar) {

        for (Batalla batalla : batallas) {

            if (batalla.getLugar().equalsIgnoreCase(lugar)) {
                return batalla;
            }
        }

        return null;
    }

    public List<Batalla> getBatallas() {
        return new ArrayList<>(batallas);
    }

    public int cantidadBatallas() {
        return batallas.size();
    }

    public int cantidadGanadas() {

        int cantidad = 0;

        for (Batalla batalla : batallas) {
            if (batalla.getEstado() instanceof EstadoGanada) {
                cantidad++;
            }
        }

        return cantidad;
    }

    public int cantidadPerdidas() {

        int cantidad = 0;

        for (Batalla batalla : batallas) {
            if (batalla.getEstado() instanceof EstadoPerdida) {
                cantidad++;
            }
        }

        return cantidad;
    }

    public double porcentajeExito() {

        if (batallas.isEmpty()) {
            return 0;
        }

        return (double) cantidadGanadas() * 100 / batallas.size();
    }

    public void registrarTactica(Tactica tactica) throws BatallaException {

        if (tactica == null) {
            throw new BatallaException("La táctica no puede ser nula");
        }

        for (Tactica disponible : tacticasDisponibles) {
            if (disponible.getNombre().equalsIgnoreCase(tactica.getNombre())) {
                throw new BatallaException("La táctica ya está registrada");
            }
        }

        tacticasDisponibles.add(tactica);
    }

    public List<String> getNombresTacticas() {

        List<String> nombres = new ArrayList<>();

        for (Tactica tactica : tacticasDisponibles) {
            nombres.add(tactica.getNombre());
        }

        return nombres;
    }

    public Tactica crearTactica(String nombre) throws BatallaException {

        if (nombre == null || nombre.isBlank()) {
            throw new BatallaException("Debe seleccionar una táctica");
        }

        for (Tactica tactica : tacticasDisponibles) {

            if (tactica.getNombre().equalsIgnoreCase(nombre)) {
                return tactica.crearNueva();
            }
        }

        throw new BatallaException("La táctica seleccionada no existe");
    }

    public void registrarTipo(Tipo tipo) throws BatallaException {

        if (tipo == null) {
            throw new BatallaException("El tipo no puede ser nulo");
        }

        if (buscarTipo(tipo.getNombre()) != null) {
            throw new BatallaException("El tipo de barco ya está registrado");
        }

        tiposDisponibles.add(tipo);
    }

    public Tipo buscarTipo(String nombre) {

        if (nombre == null) {
            return null;
        }

        for (Tipo tipo : tiposDisponibles) {
            if (tipo.getNombre().equalsIgnoreCase(nombre)) {
                return tipo;
            }
        }

        return null;
    }

    public List<Tipo> getTiposDisponibles() {
        return new ArrayList<>(tiposDisponibles);
    }

    private String generarLugarAleatorio() {

        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String nombre = "";

        for (int i = 0; i < 6; i++) {

            int indice = (int) (Math.random() * letras.length());

            nombre += letras.charAt(indice);
        }

        return nombre;
    }

}
