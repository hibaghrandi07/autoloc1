package com.example.autoloc1.repositories;

import com.example.autoloc1.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    //2 JPQL
    @Query("SELECT r FROM Reservation r JOIN r.client c WHERE c.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // 4 JPQL
    @Query("SELECT c.nom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom")
    List<Object[]> countReservationsByClient();

}
