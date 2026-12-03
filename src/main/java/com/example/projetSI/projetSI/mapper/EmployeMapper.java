package com.example.projetSI.projetSI.mapper;

import com.example.projetSI.projetSI.domain.Employe;
import com.example.projetSI.projetSI.dto.EmployeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(source = "agence.idAgence", target = "agenceId")
    EmployeDTO toDto(Employe employe);

    List<EmployeDTO> toDtoList(List<Employe> employes);

    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeDTO dto);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    void updateEntity(EmployeDTO dto, @MappingTarget Employe employe);
}