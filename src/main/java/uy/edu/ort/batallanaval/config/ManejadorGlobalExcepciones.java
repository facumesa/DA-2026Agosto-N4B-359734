package uy.edu.ort.batallanaval.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import uy.edu.ort.batallanaval.modelo.excepciones.BatallaException;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(BatallaException.class)
    public ResponseEntity<String> manejarException(BatallaException ex) {

        return ResponseEntity.status(299).body(ex.getMessage());
    }
}