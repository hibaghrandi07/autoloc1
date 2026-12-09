
package com.example.autoloc1.controllers;

import com.example.autoloc1.dto.ClientRequestDto;
import com.example.autoloc1.dto.ClientResponseDto;
import com.example.autoloc1.services.IClientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@Tag(name = "Gestion des Clients", description = "CRUD avec DTO + MapStruct")
public class ClientController {

    private final IClientService clientService;

    public ClientController(IClientService clientService) {
        this.clientService = clientService;
    }

    // POST - Ajouter un client
    @Operation(summary = "Ajouter un client")
    @PostMapping
    public ResponseEntity<ClientResponseDto> ajouterClient(
            @Valid @RequestBody ClientRequestDto clientDto) {
        ClientResponseDto nouveau = clientService.ajouterClient(clientDto);
        return new ResponseEntity<>(nouveau, HttpStatus.CREATED);
    }

    // GET ALL - Consulter tous les clients
    @Operation(summary = "Consulter tous les clients")
    @GetMapping
    public ResponseEntity<List<ClientResponseDto>> consulterClients() {
        return ResponseEntity.ok(clientService.consulterClients());
    }

    // GET BY ID - Consulter un client par ID
    @Operation(summary = "Consulter un client par ID")
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDto> consulterClientById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(clientService.consulterClientById(id));
    }

    // PUT - Modifier un client
    @Operation(summary = "Modifier un client")
    @PutMapping("/{id}")
    public ResponseEntity<ClientResponseDto> modifierClient(
            @PathVariable("id") Long id,
            @Valid @RequestBody ClientRequestDto clientDto) {
        return ResponseEntity.ok(clientService.modifierClient(id, clientDto));
    }

    // DELETE - Supprimer un client
    @Operation(summary = "Supprimer un client")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerClient(@PathVariable("id") Long id) {
        clientService.supprimerClientById(id);
        return ResponseEntity.noContent().build();
    }
}
