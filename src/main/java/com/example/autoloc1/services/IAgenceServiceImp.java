
package com.example.autoloc1.services;

import com.example.autoloc1.domain.Agence;
import com.example.autoloc1.domain.Vehicule;

import com.example.autoloc1.repositories.AgenceRepository;
import com.example.autoloc1.repositories.VehiculeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class IAgenceServiceImp implements IAgenceService {

    @Autowired
    private AgenceRepository agenceRepository;

    @Autowired
    private VehiculeRepository vehiculeRepository;

    // 1. Ajouter une agence
    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    // 2. Modifier une agence
    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    // 3. Consulter toutes les agences
    @Override
    public List<Agence> consulterAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence consulterAgenceById(Long idAgence) {
        return agenceRepository.findById(idAgence).orElse(null);
    }

    @Override
    public void supprimerAgenceById(Long idAgence) {
        agenceRepository.deleteById(idAgence);
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {

        if (agence.getVehicules() == null
                || agence.getVehicules().size() != 2) {
            throw new IllegalArgumentException(
                    "Il faut fournir exactement deux véhicules"
            );
        }

        List<Vehicule> vehicules =
                new ArrayList<>(agence.getVehicules());

        agence.setVehicules(new ArrayList<>());

        Agence nouvelleAgence = agenceRepository.save(agence);

        for (Vehicule vehicule : vehicules) {
            vehicule.setAgence(nouvelleAgence);
            vehiculeRepository.save(vehicule);
        }

        return nouvelleAgence;
    }
    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        int nombreTotal = agences.size();
        // Récupérer la date
        String dateHeure = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
        );
        System.out.println("==================");
        System.out.println("SUIVI DES AGENCES");
        System.out.println("===================");
        System.out.println("Nombre total d'agences : " + nombreTotal);
        System.out.println("Date et heure : " + dateHeure);
        System.out.println("==================");
    }
}
