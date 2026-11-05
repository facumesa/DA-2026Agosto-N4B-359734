package uy.edu.ort.batallanaval.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import uy.edu.ort.batallanaval.modelo.Fachada;

@Configuration
public class ConfigAppBatalla {

    @Bean
    public Fachada fachada() {
        return Fachada.getInstancia();
    }
}