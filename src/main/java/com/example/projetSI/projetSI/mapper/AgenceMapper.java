package com.example.projetSI.projetSI.mapper;

import com.example.projetSI.projetSI.domain.Agence;
import com.example.projetSI.projetSI.dto.AgenceDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    AgenceDTO toDto(Agence agence);

    List<AgenceDTO> toDtoList(List<Agence> agences);

    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    Agence toEntity(AgenceDTO dto);

    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    void updateEntity(AgenceDTO dto, @MappingTarget Agence agence);
}