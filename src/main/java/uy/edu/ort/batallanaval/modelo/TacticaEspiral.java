
package uy.edu.ort.batallanaval.modelo;

public class TacticaEspiral extends Tactica {

    @Override
    public Celda elegirCelda(Oceano oceano) {

        int x = (oceano.getAncho() - 1) / 2;
        int y = (oceano.getAlto() - 1) / 2;

        Celda celda = oceano.obtenerCelda(x, y);

        if (!celda.fueDisparada()) {
            return celda;
        }

        // Derecha, abajo, izquierda, arriba
        int[] dx = { 1, 0, -1, 0 };
        int[] dy = { 0, 1, 0, -1 };

        int longitud = 1;
        int direccion = 0;
        int limite = 2 * Math.max(oceano.getAncho(), oceano.getAlto());

        while (longitud <= limite) {

            for (int repeticion = 0; repeticion < 2; repeticion++) {

                for (int paso = 0; paso < longitud; paso++) {

                    x += dx[direccion];
                    y += dy[direccion];

                    celda = oceano.obtenerCelda(x, y);

                    if (celda != null && !celda.fueDisparada()) {
                        return celda;
                    }
                }

                direccion = (direccion + 1) % 4;
            }

            longitud++;
        }

        return null;
    }

    @Override
    public String getNombre() {
        return "Espiral";
    }

    @Override
    public Tactica crearNueva() {
        return new TacticaEspiral();
    }

}
