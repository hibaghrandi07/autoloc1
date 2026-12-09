
package com.example.autoloc1.controllers;

import com.example.autoloc1.domain.StatutVehicule;
import com.example.autoloc1.domain.Vehicule;
import com.example.autoloc1.services.IVehiculeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    @Autowired
    private IVehiculeService vehiculeService;

    // 1. Ajouter un véhicule
    @PostMapping
    public ResponseEntity<Vehicule> ajouterVehicule(
            @RequestBody Vehicule vehicule) {

        Vehicule nouveau = vehiculeService.ajouterVehicule(vehicule);

        return new ResponseEntity<>(nouveau, HttpStatus.CREATED);
    }

    // 2. Consulter tous les véhicules
    @GetMapping
    public ResponseEntity<List<Vehicule>> consulterVehicules() {

        List<Vehicule> vehicules = vehiculeService.consulterVehicules();

        return new ResponseEntity<>(vehicules, HttpStatus.OK);
    }

    // 3. Consulter un véhicule par ID
    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> consulterVehiculeById(
            @PathVariable("id") Long id) {

        Vehicule vehicule = vehiculeService.consulterVehiculeById(id);

        return new ResponseEntity<>(vehicule, HttpStatus.OK);
    }

    // 4. Modifier un véhicule
    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> modifierVehicule(
            @PathVariable("id") Long id,
            @RequestBody Vehicule vehicule) {

        vehicule.setIdVehicule(id);

        Vehicule modifie = vehiculeService.modifierVehicule(vehicule);

        return new ResponseEntity<>(modifie, HttpStatus.OK);
    }

    // 5. Supprimer un véhicule
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerVehicule(
            @PathVariable("id") Long id) {

        vehiculeService.supprimerVehiculeById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // 6. Affecter un équipement à un véhicule
    @PutMapping("/{idVehicule}/affecter-equipement/{idEquipement}")
    public ResponseEntity<Vehicule> affecterEquipement(
            @PathVariable("idVehicule") Long idVehicule,
            @PathVariable("idEquipement") Long idEquipement) {

        Vehicule vehicule = vehiculeService.affecterEquipement(
                idVehicule, idEquipement);

        return new ResponseEntity<>(vehicule, HttpStatus.OK);
    }

    // 7. Désaffecter un équipement d'un véhicule
    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public ResponseEntity<Vehicule> desaffecterEquipement(
            @PathVariable("idVehicule") Long idVehicule,
            @PathVariable("idEquipement") Long idEquipement) {

        Vehicule vehicule = vehiculeService.desaffecterEquipement(
                idVehicule, idEquipement);

        return new ResponseEntity<>(vehicule, HttpStatus.OK);
    }

    // ==============================================
    // RECHERCHES KEYWORDS SPRING DATA JPA
    // ==============================================

    // Scénario 1 : Rechercher les véhicules par marque
    @GetMapping("/rechercher-par-marque/{marque}")
    public ResponseEntity<List<Vehicule>> rechercherParMarque(
            @PathVariable("marque") String marque) {

        List<Vehicule> vehicules =
                vehiculeService.rechercherVehiculesParMarque(marque);

        return new ResponseEntity<>(vehicules, HttpStatus.OK);
    }

    // Scénario 5 : Rechercher les véhicules dont la marque contient une chaîne saisie
    @GetMapping("/recherche/marque-contenant/{chaine}")
    public ResponseEntity<List<Vehicule>> rechercherParMarqueContenant(
            @PathVariable("chaine") String chaine) {
        List<Vehicule> vehicules =
                vehiculeService.rechercherVehiculesParMarqueContenant(chaine);
        return new ResponseEntity<>(vehicules, HttpStatus.OK);
    }
    @GetMapping("/recherche/tarif-superieur/{tarif}")
    public ResponseEntity<List<Vehicule>> rechercherParTarifSuperieur(
            @PathVariable("tarif") BigDecimal tarif) {
        List<Vehicule> vehicules =
                vehiculeService.rechercherVehiculesParTarifSuperieur(tarif);
        return new ResponseEntity<>(vehicules, HttpStatus.OK);
    }
    @GetMapping("/recherche/marque-disponible/{marque}")
    public ResponseEntity<List<Vehicule>> rechercherParMarqueEtDisponible(
            @PathVariable("marque") String marque) {
        List<Vehicule> vehicules =
                vehiculeService.rechercherVehiculesParMarqueEtStatut(
                        marque, StatutVehicule.DISPONIBLE);
        return new ResponseEntity<>(vehicules, HttpStatus.OK);
    }
    @GetMapping("/recherche/disponibles-tri-tarif")
    public ResponseEntity<List<Vehicule>> rechercherDisponiblesTriesParTarif() {

        List<Vehicule> vehicules =
                vehiculeService.rechercherVehiculesDisponiblesTriesParTarifAsc();
        return new ResponseEntity<>(vehicules, HttpStatus.OK);
    }

    // ==============================================
    // RECHERCHES JPQL (@Query)
    // ==============================================

    // Exercice 1 JPQL : Afficher les véhicules appartenant à une agence donnée
    @GetMapping("/jpql/agence/{idAgence}")
    public ResponseEntity<List<Vehicule>> getVehiculesByAgence(
            @PathVariable("idAgence") Long idAgence) {
        List<Vehicule> vehicules = vehiculeService.getVehiculesByAgence(idAgence);
        return new ResponseEntity<>(vehicules, HttpStatus.OK);
    }

    // Exercice 3 JPQL : Compter les véhicules de chaque agence
    @GetMapping("/jpql/count-par-agence")
    public ResponseEntity<List<Object[]>> countVehiculesByAgence() {
        List<Object[]> counts = vehiculeService.countVehiculesByAgence();
        return new ResponseEntity<>(counts, HttpStatus.OK);
    }
}
