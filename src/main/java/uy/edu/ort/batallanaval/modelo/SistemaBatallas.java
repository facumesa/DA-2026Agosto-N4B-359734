package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

public class SistemaBatallas {

    private List<Batalla> batallas = new ArrayList<>();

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
