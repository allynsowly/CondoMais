package br.com.condomais.ocorrencia.mapper;

import br.com.condomais.ocorrencia.DTOs.OcorrenciaCreateDTO;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaResponseDTO;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaUpdateDTO;
import br.com.condomais.ocorrencia.model.Ocorrencia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface OcorrenciaMapper {

    // protocolo, data, status, morador, apartamento e responsável são definidos no service
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "protocolo", ignore = true)
    @Mapping(target = "dataRegistro", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "morador", ignore = true)
    @Mapping(target = "apartamento", ignore = true)
    @Mapping(target = "responsavel", ignore = true)
    Ocorrencia toEntity(OcorrenciaCreateDTO createDTO);

    OcorrenciaResponseDTO toResponseDto(Ocorrencia entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "protocolo", ignore = true)
    @Mapping(target = "dataRegistro", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "morador", ignore = true)
    @Mapping(target = "apartamento", ignore = true)
    @Mapping(target = "responsavel", ignore = true)
    void updateEntityFromDto(OcorrenciaUpdateDTO updateDTO, @MappingTarget Ocorrencia entity);
}