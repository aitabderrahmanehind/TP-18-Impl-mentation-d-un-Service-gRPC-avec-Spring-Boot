package org.example.grpc2.controllers;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.example.grpc2.entities.Compte;
import org.example.grpc2.services.CompteService;
import org.example.grpc2.stubs.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Implémentation du service gRPC pour la gestion des comptes bancaires.
 * Cette classe expose les méthodes RPC définies dans le fichier .proto
 */
@GrpcService
public class CompteServiceImpl extends CompteServiceGrpc.CompteServiceImplBase {

    private final CompteService serviceCompte;

    /**
     * Injection du service métier via le constructeur
     * 
     * @param serviceCompte le service de gestion des comptes
     */
    public CompteServiceImpl(CompteService serviceCompte) {
        this.serviceCompte = serviceCompte;
    }

    /**
     * Récupère tous les comptes de la base de données
     * RPC: AllComptes
     */
    @Override
    public void allComptes(GetAllComptesRequest requete, StreamObserver<GetAllComptesResponse> observateur) {
        // Convertir les entités JPA en messages Protobuf
        List<org.example.grpc2.stubs.Compte> listeComptes = serviceCompte.findAllComptes()
                .stream()
                .map(this::convertirVersProto)
                .collect(Collectors.toList());

        // Construire et envoyer la réponse
        GetAllComptesResponse reponse = GetAllComptesResponse.newBuilder()
                .addAllComptes(listeComptes)
                .build();

        observateur.onNext(reponse);
        observateur.onCompleted();
    }

    /**
     * Récupère un compte spécifique par son ID
     * RPC: CompteById
     */
    @Override
    public void compteById(GetCompteByIdRequest requete, StreamObserver<GetCompteByIdResponse> observateur) {
        String idRecherche = requete.getId();
        Compte compteTrouve = serviceCompte.findCompteById(idRecherche);

        if (compteTrouve != null) {
            org.example.grpc2.stubs.Compte compteProto = convertirVersProto(compteTrouve);
            GetCompteByIdResponse reponse = GetCompteByIdResponse.newBuilder()
                    .setCompte(compteProto)
                    .build();
            observateur.onNext(reponse);
        } else {
            observateur.onError(new Throwable("Aucun compte trouvé avec l'ID: " + idRecherche));
        }
        observateur.onCompleted();
    }

    /**
     * Calcule et retourne les statistiques des soldes
     * RPC: TotalSolde
     */
    @Override
    public void totalSolde(GetTotalSoldeRequest requete, StreamObserver<GetTotalSoldeResponse> observateur) {
        Map<String, Number> donneesStat = serviceCompte.getTotalSoldeStats();

        // Construire le message de statistiques
        SoldeStats statistiques = SoldeStats.newBuilder()
                .setCount(donneesStat.get("count").intValue())
                .setSum(donneesStat.get("sum").floatValue())
                .setAverage(donneesStat.get("average").floatValue())
                .build();

        GetTotalSoldeResponse reponse = GetTotalSoldeResponse.newBuilder()
                .setStats(statistiques)
                .build();

        observateur.onNext(reponse);
        observateur.onCompleted();
    }

    /**
     * Crée un nouveau compte dans la base de données
     * RPC: SaveCompte
     */
    @Override
    public void saveCompte(SaveCompteRequest requete, StreamObserver<SaveCompteResponse> observateur) {
        CompteRequest donneesCompte = requete.getCompte();

        // Créer une nouvelle entité JPA à partir de la requête
        Compte nouvelleEntite = new Compte();
        nouvelleEntite.setSolde(donneesCompte.getSolde());
        nouvelleEntite.setDateCreation(donneesCompte.getDateCreation());
        nouvelleEntite.setType(donneesCompte.getType().name());

        // Sauvegarder et obtenir le compte avec l'ID généré
        Compte compteSauvegarde = serviceCompte.saveCompte(nouvelleEntite);

        // Construire la réponse avec le compte créé
        org.example.grpc2.stubs.Compte compteProtoResult = convertirVersProto(compteSauvegarde);
        SaveCompteResponse reponse = SaveCompteResponse.newBuilder()
                .setCompte(compteProtoResult)
                .build();

        observateur.onNext(reponse);
        observateur.onCompleted();
    }

    /**
     * Méthode utilitaire pour convertir une entité JPA en message Protobuf
     * 
     * @param entite l'entité Compte JPA
     * @return le message Protobuf correspondant
     */
    private org.example.grpc2.stubs.Compte convertirVersProto(Compte entite) {
        return org.example.grpc2.stubs.Compte.newBuilder()
                .setId(entite.getId())
                .setSolde(entite.getSolde())
                .setDateCreation(entite.getDateCreation())
                .setType(TypeCompte.valueOf(entite.getType()))
                .build();
    }
}