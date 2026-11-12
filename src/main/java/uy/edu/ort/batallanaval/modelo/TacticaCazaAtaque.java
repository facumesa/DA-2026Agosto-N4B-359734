
package uy.edu.ort.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

public class TacticaCazaAtaque extends Tactica {

    private List<Celda> impactos;

    public TacticaCazaAtaque() {
        impactos = new ArrayList<>();
    }

    @Override
    public Celda elegirCelda(Oceano oceano) {

        if (!impactos.isEmpty()) {
            Celda celda = elegirAtaque(oceano);

            if (celda != null) {
                return celda;
            }
        }

        // Si no hay impactos pendientes, buscamos al azar.
        List<Celda> disponibles = new ArrayList<>();

        for (int y = 0; y < oceano.getAlto(); y++) {
            for (int x = 0; x < oceano.getAncho(); x++) {

                Celda celda = oceano.obtenerCelda(x, y);

                if (!celda.fueDisparada()) {
                    disponibles.add(celda);
                }
            }
        }

        if (disponibles.isEmpty()) {
            return null;
        }

        int indice = (int) (Math.random() * disponibles.size());
        return disponibles.get(indice);
    }

    private Celda elegirAtaque(Oceano oceano) {

        if (impactos.size() >= 2) {
            Celda primero = impactos.get(0);
            Celda segundo = impactos.get(1);

            if (primero.getY() == segundo.getY()) {
                int menorX = primero.getX();
                int mayorX = primero.getX();

                for (Celda impacto : impactos) {
                    menorX = Math.min(menorX, impacto.getX());
                    mayorX = Math.max(mayorX, impacto.getX());
                }

                Celda celda = disponible(oceano, menorX - 1, primero.getY());

                if (celda != null) {
                    return celda;
                }

                return disponible(oceano, mayorX + 1, primero.getY());
            }

            if (primero.getX() == segundo.getX()) {
                int menorY = primero.getY();
                int mayorY = primero.getY();

                for (Celda impacto : impactos) {
                    menorY = Math.min(menorY, impacto.getY());
                    mayorY = Math.max(mayorY, impacto.getY());
                }

                Celda celda = disponible(oceano, primero.getX(), menorY - 1);

                if (celda != null) {
                    return celda;
                }

                return disponible(oceano, primero.getX(), mayorY + 1);
            }
        }

        // Con un impacto, todavía no conocemos la orientación.
        for (Celda impacto : impactos) {
            int x = impacto.getX();
            int y = impacto.getY();

            Celda celda = disponible(oceano, x + 1, y);

            if (celda != null) {
                return celda;
            }

            celda = disponible(oceano, x - 1, y);

            if (celda != null) {
                return celda;
            }

            celda = disponible(oceano, x, y + 1);

            if (celda != null) {
                return celda;
            }

            celda = disponible(oceano, x, y - 1);

            if (celda != null) {
                return celda;
            }
        }

        return null;
    }

    private Celda disponible(Oceano oceano, int x, int y) {

        Celda celda = oceano.obtenerCelda(x, y);

        if (celda != null && !celda.fueDisparada()) {
            return celda;
        }

        return null;
    }

    @Override
    public void registrarResultado(Disparo disparo) {

        if (disparo.getResultado() == ResultadoDisparo.IMPACTO) {
            impactos.add(disparo.getCelda());
        }

        if (disparo.getResultado() == ResultadoDisparo.HUNDIDO) {
            impactos.clear();
        }
    }

    @Override
    public String getNombre() {
        return "CazaAtaque";
    }

    @Override
    public Tactica crearNueva() {
        return new TacticaCazaAtaque();
    }

}
