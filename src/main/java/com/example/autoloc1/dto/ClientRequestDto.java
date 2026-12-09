package com.example.autoloc1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO reçu par l'API lors de l'ajout / la modification d'un client
// (pas d'id, pas de date d'inscription, pas de réservations : gérés par le serveur)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDto {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    // Facultatif
    @Email(message = "L'email n'est pas valide")
    private String email;

    // Facultatif
    @Pattern(regexp = "^\\+?[0-9]{8,15}$", message = "Le téléphone n'est pas valide")
    private String telephone;

    @NotBlank(message = "Le numéro de permis est obligatoire")
    private String numPermis;
}
