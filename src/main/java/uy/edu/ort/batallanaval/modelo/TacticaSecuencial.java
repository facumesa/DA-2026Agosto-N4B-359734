package uy.edu.ort.batallanaval.modelo;

public class TacticaSecuencial extends Tactica {

    @Override
    public Celda elegirCelda(Oceano oceano) {

        for (int y = 0; y < oceano.getAlto(); y++) {
            for (int x = 0; x < oceano.getAncho(); x++) {

                Celda celda = oceano.obtenerCelda(x, y);

                if (!celda.fueDisparada()) {
                    return celda;
                }
            }
        }

        return null;
    }

    @Override
    public String getNombre() {
        return "Secuencial";
    }

    @Override
    public Tactica crearNueva() {
        return new TacticaSecuencial();
    }

}
