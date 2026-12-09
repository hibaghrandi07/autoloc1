package com.example.autoloc1.mappers;

import com.example.autoloc1.domain.Client;
import com.example.autoloc1.dto.ClientRequestDto;
import com.example.autoloc1.dto.ClientResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

// MapStruct génère l'implémentation (ClientMapperImpl) à la compilation
@Mapper(componentModel = "spring")
public interface ClientMapper {

    // RequestDto -> Entité JPA
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto dto);

    // Entité JPA -> ResponseDto
    ClientResponseDto toResponseDto(Client client);

    List<ClientResponseDto> toResponseDtoList(List<Client> clients);

    // Met à jour un client existant à partir d'un RequestDto
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntityFromDto(ClientRequestDto dto, @MappingTarget Client client);
}
