package com.example.autoloc1.services;

import com.example.autoloc1.domain.Client;
import com.example.autoloc1.dto.ClientRequestDto;
import com.example.autoloc1.dto.ClientResponseDto;
import com.example.autoloc1.exceptions.ResourceNotFoundException;
import com.example.autoloc1.mappers.ClientMapper;
import com.example.autoloc1.repositories.ClientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
public class IClientServiceImp implements IClientService {

    private static final ZoneId ZONE_TUNIS = ZoneId.of("Africa/Tunis");

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public IClientServiceImp(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto clientDto) {
        Client client = clientMapper.toEntity(clientDto);       // DTO -> Entité
        client.setDateInscription(LocalDate.now(ZONE_TUNIS));    // fixée par le serveur
        Client enregistre = clientRepository.save(client);
        return clientMapper.toResponseDto(enregistre);           // Entité -> DTO
    }

    @Override
    public ClientResponseDto modifierClient(Long idClient, ClientRequestDto clientDto) {
        Client client = trouverClient(idClient);
        clientMapper.updateEntityFromDto(clientDto, client);
        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    public List<ClientResponseDto> consulterClients() {
        return clientMapper.toResponseDtoList(clientRepository.findAll());
    }

    @Override
    public ClientResponseDto consulterClientById(Long idClient) {
        return clientMapper.toResponseDto(trouverClient(idClient));
    }

    @Override
    public void supprimerClientById(Long idClient) {
        clientRepository.delete(trouverClient(idClient));
    }

    private Client trouverClient(Long idClient) {
        return clientRepository.findById(idClient)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Client introuvable avec l'id : " + idClient));
    }
}
