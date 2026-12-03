package com.example.projetSI.projetSI.mapper;

import com.example.projetSI.projetSI.domain.Contrat;
import com.example.projetSI.projetSI.dto.ContratDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContractMapper {

    @Mapping(source = "reservation.idReservation", target = "reservationId")
    ContratDTO toDto(Contrat contrat);

    List<ContratDTO> toDtoList(List<Contrat> contrats);

    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratDTO dto);

    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    void updateEntity(ContratDTO dto, @MappingTarget Contrat contrat);
}