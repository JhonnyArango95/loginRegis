package com.tallerpro.tallerproapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder; // <-- 1. IMPORTA ESTO
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer; // <-- 2. IMPORTA ESTO

@SpringBootApplication
public class TallerproApiApplication extends SpringBootServletInitializer { // <-- 3. EXTIENDE DE ESTA CLASE

    public static void main(String[] args) {
        SpringApplication.run(TallerproApiApplication.class, args);
    }

    // 4. AGREGA ESTE MÉTODO COMPLETO
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(TallerproApiApplication.class);
    }
}