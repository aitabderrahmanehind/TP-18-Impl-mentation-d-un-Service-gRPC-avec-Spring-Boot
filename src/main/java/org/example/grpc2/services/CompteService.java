package org.example.grpc2.services;

import org.example.grpc2.entities.Compte;
import org.example.grpc2.repositories.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service métier pour la gestion des comptes bancaires.
 * Fournit les opérations CRUD et les statistiques.
 */
@Service
@Transactional
public class CompteService {

    private final CompteRepository repository;

    /**
     * Constructeur avec injection de dépendance du repository
     * 
     * @param repository le repository des comptes
     */
    public CompteService(CompteRepository repository) {
        this.repository = repository;
    }

    /**
     * Récupère la liste complète de tous les comptes
     * 
     * @return liste des comptes
     */
    public List<Compte> findAllComptes() {
        return repository.findAll();
    }

    /**
     * Recherche un compte par son identifiant
     * 
     * @param id identifiant du compte
     * @return le compte trouvé ou null
     */
    public Compte findCompteById(String id) {
        Optional<Compte> optionalCompte = repository.findById(id);
        return optionalCompte.orElse(null);
    }

    /**
     * Sauvegarde un nouveau compte ou met à jour un existant
     * 
     * @param compte le compte à sauvegarder
     * @return le compte sauvegardé avec son ID
     */
    public Compte saveCompte(Compte compte) {
        return repository.save(compte);
    }

    /**
     * Calcule les statistiques globales des soldes:
     * - Nombre total de comptes
     * - Somme des soldes
     * - Moyenne des soldes
     *
     * @return Map contenant les statistiques
     */
    public Map<String, Number> getTotalSoldeStats() {
        List<Compte> listeComptes = repository.findAll();

        int nombreComptes = listeComptes.size();
        double sommeSoldes = listeComptes.stream()
                .mapToDouble(Compte::getSolde)
                .sum();
        float moyenneSoldes = nombreComptes > 0 ? (float) (sommeSoldes / nombreComptes) : 0f;

        Map<String, Number> statistiques = new HashMap<>();
        statistiques.put("count", nombreComptes);
        statistiques.put("sum", (float) sommeSoldes);
        statistiques.put("average", moyenneSoldes);

        return statistiques;
    }
}
