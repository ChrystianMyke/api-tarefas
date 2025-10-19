package com.api.tarefas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TarefasApplication {

    public static void main(String[] args) {
        SpringApplication.run(TarefasApplication.class, args);
        System.out.println("===========================================");
        System.out.println("API de Tarefas iniciada com sucesso!");
        System.out.println("Acesse: http://localhost:8080/api/tarefas");
        System.out.println("===========================================");
    }
}
