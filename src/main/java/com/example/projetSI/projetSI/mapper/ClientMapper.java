package com.example.projetSI.projetSI.mapper;

import com.example.projetSI.projetSI.domain.Client;
import com.example.projetSI.projetSI.dto.ClientDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientDTO toDto(Client client);

    List<ClientDTO> toDtoList(List<Client> clients);

    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientDTO dto);

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntity(ClientDTO dto, @MappingTarget Client client);
}