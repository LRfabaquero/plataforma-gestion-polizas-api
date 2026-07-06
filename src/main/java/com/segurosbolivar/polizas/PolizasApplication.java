// PolizasApplication.java
package com.segurosbolivar.polizas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync  // Habilitar procesamiento asíncrono para notificaciones
public class PolizasApplication {

    public static void main(String[] args) {
        SpringApplication.run(PolizasApplication.class, args);
    }
}