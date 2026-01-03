package org.example.grpc2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale pour démarrer l'application Spring Boot
 * avec le support gRPC pour la gestion des comptes bancaires.
 */
@SpringBootApplication
public class Grpc2Application {

    /**
     * Point d'entrée de l'application
     * 
     * @param args arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(Grpc2Application.class, args);
        System.out.println("==> Application gRPC démarrée avec succès!");
    }

}
