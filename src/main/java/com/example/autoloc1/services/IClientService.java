package com.example.autoloc1.services;

import com.example.autoloc1.dto.ClientRequestDto;
import com.example.autoloc1.dto.ClientResponseDto;
import java.util.List;

public interface IClientService {
    ClientResponseDto ajouterClient(ClientRequestDto clientDto);
    ClientResponseDto modifierClient(Long idClient, ClientRequestDto clientDto);
    List<ClientResponseDto> consulterClients();
    ClientResponseDto consulterClientById(Long idClient);
    void supprimerClientById(Long idClient);
}
