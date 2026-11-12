package uy.edu.ort.batallanaval;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import uy.edu.ort.batallanaval.modelo.DatosPrueba;

@SpringBootApplication
public class BatallanavalApplication {

	public static void main(String[] args) {
		SpringApplication.run(BatallanavalApplication.class, args);

		DatosPrueba.cargar();
		DatosPrueba.test();
	}

}
