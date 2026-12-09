package com.example.autoloc1.services;

import com.example.autoloc1.domain.Reservation;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    List<Reservation> consulterReservations();
    Reservation consulterReservationById(Long idReservation);
    void supprimerReservationById(Long idReservation);

    // Exercice 2 JPQL : Afficher les réservations effectuées par un client
    List<Reservation> getReservationsByClient(Long idClient);

    // Exercice 4 JPQL : Compter les réservations effectuées par chaque client
    List<Object[]> countReservationsByClient();
}
