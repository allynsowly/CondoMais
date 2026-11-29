package br.com.condomais.apartamento.mapper;

import br.com.condomais.apartamento.DTOs.ApartamentoCreateDTO;
import br.com.condomais.apartamento.DTOs.ApartamentoResponseDTO;
import br.com.condomais.apartamento.DTOs.ApartamentoUpdateDTO;
import br.com.condomais.apartamento.model.Apartamento;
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
public interface ApartamentoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "moradores", ignore = true)
    Apartamento toEntity(ApartamentoCreateDTO createDTO);

    // moradores: List<Morador> -> List<MoradorResumoDTO> é gerado automaticamente
    ApartamentoResponseDTO toResponseDto(Apartamento entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "moradores", ignore = true)
    void updateEntityFromDto(ApartamentoUpdateDTO updateDTO, @MappingTarget Apartamento entity);
}