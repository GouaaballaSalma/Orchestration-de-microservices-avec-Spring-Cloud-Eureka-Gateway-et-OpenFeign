package com.ma.tp18.voiture;

// Importations des dépendances de données pour le CommandLineRunner
import com.ma.tp18.voiture.entities.Client;
import com.ma.tp18.voiture.entities.Voiture;
import com.ma.tp18.voiture.repository.ClientService;
import com.ma.tp18.voiture.repository.VoitureRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@EnableFeignClients
@EnableDiscoveryClient // Permet de s'enregistrer auprès d'Eureka
@SpringBootApplication
public class VoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoitureApplication.class, args);
    }

    @Bean
    @Profile("!test") // Empêche l'exécution durant les tests unitaires Maven
    CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository, ClientService clientService){
        return args -> {

            try {
                System.out.println("----------------------------------------------");
                System.out.println("ATTENTE: Lancement de SERVICE-CLIENT. Attente de 10 secondes...");
                // Attente de 10 secondes (10000 millisecondes)
                Thread.sleep(10000);
                System.out.println("ATTENTE TERMINÉE. Tentative d'appel Feign...");
                System.out.println("----------------------------------------------");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("L'attente a été interrompue.");
            }

            // --- Logique d'appel Feign ---

            Client c1 = clientService.clientById(2L);
            Client c2 = clientService.clientById(1L);

            System.out.println("**************************");
            System.out.println("Id est :" + c2.getId());
            System.out.println("Nom est :" + c2.getNom());
            System.out.println("**************************");
            System.out.println("**************************");
            System.out.println("Id est :" + c1.getId());
            System.out.println("Nom est :" + c1.getNom());
            System.out.println("Age est :" + c1.getAge());
            System.out.println("**************************");

            // CORRECTION JPA : Passage de NULL pour l'ID initial.
            // JPA va auto-générer les IDs 1, 2, 3... et éviter l'exception StaleObjectStateException.
            voitureRepository.save(new Voiture(null, "Toyota", "A 25 333", "Corolla", 1L, c2));
            voitureRepository.save(new Voiture(null, "Renault", "B 6 3456", "Megane", 1L, c2));
            voitureRepository.save(new Voiture(null, "Peugeot", "A 55 4444", "301", 2L, c1));
        };
    }

}