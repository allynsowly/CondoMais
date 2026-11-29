package br.com.condomais.aviso.mapper;

import br.com.condomais.aviso.DTOs.AvisoCreateDTO;
import br.com.condomais.aviso.DTOs.AvisoResponseDTO;
import br.com.condomais.aviso.DTOs.AvisoUpdateDTO;
import br.com.condomais.aviso.model.Aviso;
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
public interface AvisoMapper {

    // autor (token) e dataPublicacao (servidor) são definidos no service
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "autor", ignore = true)
    @Mapping(target = "dataPublicacao", ignore = true)
    Aviso toEntity(AvisoCreateDTO createDTO);

    // autor: Morador -> MoradorResumoDTO é gerado automaticamente
    AvisoResponseDTO toResponseDto(Aviso entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "autor", ignore = true)
    @Mapping(target = "dataPublicacao", ignore = true)
    void updateEntityFromDto(AvisoUpdateDTO updateDTO, @MappingTarget Aviso entity);
}