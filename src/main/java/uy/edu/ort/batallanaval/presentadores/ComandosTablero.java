
package uy.edu.ort.batallanaval.presentadores;

import uy.edu.ort.batallanaval.modelo.Barco;
import uy.edu.ort.batallanaval.modelo.Celda;
import uy.edu.ort.batallanaval.modelo.Flota;

public class ComandosTablero {

    public static Commands mostrarBarco(Barco barco) {

        Commands comandos = Commands.create();

        for (Celda celda : barco.getCeldas()) {

            comandos.add(new Command(
                    "mostrarAguasPropias",
                    new ValorDto(
                            celda.getY(),
                            celda.getX(),
                            "barco")));
        }

        return comandos;
    }

    public static Commands mostrarFlotaEnemiga(Flota flota) {

        Commands comandos = Commands.create();

        for (Barco barco : flota.getBarcos()) {

            for (Celda celda : barco.getCeldas()) {

                if (!celda.fueDisparada()) {

                    comandos.add(new Command(
                            "mostrarAguasEnemigas",
                            new ValorDto(
                                    celda.getY(),
                                    celda.getX(),
                                    "barco")));
                }
            }
        }

        return comandos;
    }

    public static Commands mostrarFlotaPropia(Flota flota) {

        Commands comandos = Commands.create();

        for (Barco barco : flota.getBarcos()) {

            if (barco.estaPosicionado()) {
                comandos.getCommands().addAll(
                        mostrarBarco(barco).getCommands());
            }
        }

        return comandos;
    }
}
