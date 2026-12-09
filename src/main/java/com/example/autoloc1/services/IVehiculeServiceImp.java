
package com.example.autoloc1.services;

import com.example.autoloc1.domain.Vehicule;
import com.example.autoloc1.domain.Equipement;
import com.example.autoloc1.domain.StatutVehicule;

import com.example.autoloc1.exceptions.ResourceNotFoundException;
import com.example.autoloc1.repositories.VehiculeRepository;
import com.example.autoloc1.repositories.EquipementRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.scheduling.annotation.Scheduled;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;

@Slf4j
@Service
public class IVehiculeServiceImp implements IVehiculeService {

    private static final DateTimeFormatter FORMAT_DATE =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private static final String SEPARATEUR = "============================";
    private static final String VEHICULE_INTROUVABLE = "Véhicule introuvable";
    private static final ZoneId ZONE_TUNIS = ZoneId.of("Africa/Tunis");

    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    // Injection par constructeur (au lieu de @Autowired sur les champs)
    public IVehiculeServiceImp(VehiculeRepository vehiculeRepository,
                               EquipementRepository equipementRepository) {
        this.vehiculeRepository = vehiculeRepository;
        this.equipementRepository = equipementRepository;
    }

    // ==============================================
    // 1. Ajouter un véhicule
    // ==============================================
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    // ==============================================
    // 2. Modifier un véhicule
    // ==============================================
    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    // ==============================================
    // 3. Consulter tous les véhicules
    // ==============================================
    @Override
    public List<Vehicule> consulterVehicules() {
        return vehiculeRepository.findAll();
    }

    // ==============================================
    // 4. Consulter un véhicule par ID
    // ==============================================
    @Override
    public Vehicule consulterVehiculeById(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).orElse(null);
    }

    // ==============================================
    // 5. Supprimer un véhicule
    // ==============================================
    @Override
    public void supprimerVehiculeById(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    // ==============================================
    // 6. Affecter un équipement à un véhicule
    // ==============================================
    @Override
    @Transactional
    public Vehicule affecterEquipement(
            Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository
                .findById(idVehicule)
                .orElseThrow(() ->
                        new ResourceNotFoundException(VEHICULE_INTROUVABLE));

        Equipement equipement = equipementRepository
                .findById(idEquipement)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Équipement introuvable"));

        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }

        boolean existe = vehicule.getEquipements()
                .stream()
                .anyMatch(e ->
                        idEquipement.equals(e.getIdEquipement()));

        if (!existe) {
            vehicule.getEquipements().add(equipement);
        }

        return vehiculeRepository.save(vehicule);
    }

    // ==============================================
    // 7. Désaffecter un équipement d'un véhicule
    // ==============================================
    @Override
    @Transactional
    public Vehicule desaffecterEquipement(
            Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository
                .findById(idVehicule)
                .orElseThrow(() ->
                        new ResourceNotFoundException(VEHICULE_INTROUVABLE));

        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().removeIf(
                    equipement ->
                            idEquipement.equals(
                                    equipement.getIdEquipement()));
        }

        return vehiculeRepository.save(vehicule);
    }

    // ==============================================
    // 8. METHODES DE RECHERCHE (KEYWORDS SPRING DATA JPA)
    // ==============================================

    // Scénario 1 : Rechercher par marque
    @Override
    public List<Vehicule> rechercherVehiculesParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    // Scénario 5 : Rechercher les véhicules dont la marque contient une chaîne
    @Override
    public List<Vehicule> rechercherVehiculesParMarqueContenant(String chaine) {
        return vehiculeRepository.findByMarqueContaining(chaine);
    }

    // Scénario 8 : Rechercher les véhicules dont le tarif est supérieur à un montant
    @Override
    public List<Vehicule> rechercherVehiculesParTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    // Scénario 11 : Rechercher les véhicules d'une marque donnée ET ayant le statut DISPONIBLE
    @Override
    public List<Vehicule> rechercherVehiculesParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    // Scénario 17 : Afficher les véhicules disponibles classés par tarif croissant
    @Override
    public List<Vehicule> rechercherVehiculesDisponiblesTriesParTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    //Afficher les véhicules appartenant à une agence donnée
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }
    //Compter les véhicules de chaque agence
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }


    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {

        List<Vehicule> vehicules = vehiculeRepository.findAll();

        int nombreTotal = vehicules.size();

        String dateHeure = LocalDateTime.now(ZONE_TUNIS).format(FORMAT_DATE);

        log.info(SEPARATEUR);
        log.info("    ACTUALISATION DES VEHICULES");
        log.info(SEPARATEUR);
        log.info("Nombre total de véhicules : {}", nombreTotal);
        log.info("Date et heure : {}", dateHeure);
        log.info(SEPARATEUR);
    }
    @Scheduled(cron = "0 0 9 * * MON", zone = "Africa/Tunis")
    public void genererRapportVehicules() {

        List<Vehicule> vehicules = vehiculeRepository.findAll();

        int nombreTotal = vehicules.size();

        String dateHeure = LocalDateTime.now(ZONE_TUNIS).format(FORMAT_DATE);

        log.info(SEPARATEUR);
        log.info("    RAPPORT HEBDOMADAIRE VEHICULES");
        log.info(SEPARATEUR);
        log.info("Nombre total de véhicules : {}", nombreTotal);
        log.info("Date et heure de génération : {}", dateHeure);
        log.info(SEPARATEUR);
    }
}
