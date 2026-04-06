package com.fateczl.acervo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // Marca como a classe principal do Spring Boot
public class AcervoWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(AcervoWebApplication.class, args);  // Inicia a aplicação Spring Boot
    }
}