
package com.example.autoloc1.services;

import com.example.autoloc1.domain.Vehicule;
import java.util.List;

public interface IVehiculeService {

    // 1. Ajouter un véhicule
    Vehicule ajouterVehicule(Vehicule vehicule);

    // 2. Modifier un véhicule
    Vehicule modifierVehicule(Vehicule vehicule);

    // 3. Consulter tous les véhicules
    List<Vehicule> consulterVehicules();

    // 4. Consulter un véhicule par ID
    Vehicule consulterVehiculeById(Long idVehicule);

    // 5. Supprimer un véhicule
    void supprimerVehiculeById(Long idVehicule);

    //Affecter un équipement à un véhicule
    Vehicule affecterEquipement(
            Long idVehicule, Long idEquipement);

    // Désaffecter un équipement d'un véhicule
    Vehicule desaffecterEquipement(
            Long idVehicule, Long idEquipement);

    // Scénario 1 : Rechercher les véhicules par marque
    List<Vehicule> rechercherVehiculesParMarque(String marque);

    // Scénario 5 : Rechercher les véhicules dont la marque contient une chaîne saisie
    List<Vehicule> rechercherVehiculesParMarqueContenant(String chaine);

    // Scénario 8 : Rechercher les véhicules dont le tarif est supérieur à un montant donné (ex: 100 DT)
    List<Vehicule> rechercherVehiculesParTarifSuperieur(java.math.BigDecimal tarif);

    // Scénario 11 : Rechercher les véhicules d'une marque donnée ET ayant le statut DISPONIBLE
    List<Vehicule> rechercherVehiculesParMarqueEtStatut(String marque, com.example.autoloc1.domain.StatutVehicule statut);


    List<Vehicule> rechercherVehiculesDisponiblesTriesParTarifAsc();

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Object[]> countVehiculesByAgence();
}
