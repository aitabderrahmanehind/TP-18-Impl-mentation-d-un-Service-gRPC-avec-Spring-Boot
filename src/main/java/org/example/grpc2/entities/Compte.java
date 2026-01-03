package org.example.grpc2.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité JPA représentant un compte bancaire dans la base de données.
 * Utilise Lombok pour générer le code boilerplate automatiquement.
 */
@Entity
@Table(name = "comptes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Compte {

    /**
     * Identifiant unique du compte (UUID généré automatiquement)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /**
     * Solde actuel du compte en dirhams
     */
    private float solde;

    /**
     * Date de création du compte (format: yyyy-MM-dd)
     */
    private String dateCreation;

    /**
     * Type de compte: COURANT ou EPARGNE
     */
    private String type;
}
