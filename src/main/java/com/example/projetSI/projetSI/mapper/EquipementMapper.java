package com.example.projetSI.projetSI.mapper;

import com.example.projetSI.projetSI.domain.Equipement;
import com.example.projetSI.projetSI.dto.EquipmentDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    EquipmentDTO toDto(Equipement equipement);

    List<EquipmentDTO> toDtoList(List<Equipement> equipements);

    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipmentDTO dto);

    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    void updateEntity(EquipmentDTO dto, @MappingTarget Equipement equipement);
}