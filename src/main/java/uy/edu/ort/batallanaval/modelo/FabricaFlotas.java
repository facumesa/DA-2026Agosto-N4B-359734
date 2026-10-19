package uy.edu.ort.batallanaval.modelo;

public class FabricaFlotas {

    public static Flota crearFlota(Configuracion configuracion) {

        Flota flota = new Flota();

        for (DetalleConfiguracion detalle : configuracion.getDetalles()) {

            Tipo tipo = detalle.getTipo();
            int cantidad = detalle.getCantidad();

            for (int i = 0; i < cantidad; i++) {

                Barco barco = new Barco(tipo);
                flota.agregarBarco(barco);
            }
        }

        return flota;
    }
}
