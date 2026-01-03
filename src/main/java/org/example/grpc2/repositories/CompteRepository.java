package org.example.grpc2.repositories;

import org.example.grpc2.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository Spring Data JPA pour la gestion des opérations
 * de base de données sur l'entité Compte.
 *
 * Hérite de JpaRepository pour bénéficier des méthodes CRUD standard.
 */
@Repository
public interface CompteRepository extends JpaRepository<Compte, String> {

    // Les méthodes CRUD de base sont héritées de JpaRepository:
    // - findAll() : récupérer tous les comptes
    // - findById(id) : récupérer un compte par ID
    // - save(compte) : sauvegarder un compte
    // - deleteById(id) : supprimer un compte par ID
}
