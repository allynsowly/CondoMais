package br.com.condomais.morador.mapper;

import br.com.condomais.morador.DTOs.MoradorCreateDTO;
import br.com.condomais.morador.DTOs.MoradorResponseDTO;
import br.com.condomais.morador.DTOs.MoradorUpdateDTO;
import br.com.condomais.morador.model.Morador;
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
public interface MoradorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "apartamento", ignore = true)
    Morador toEntity(MoradorCreateDTO createDTO);

    // apartamento: Apartamento -> ApartamentoResumoDTO é gerado automaticamente
    MoradorResponseDTO toResponseDto(Morador entity);

    @Mapping(source = "apartamento.id", target = "apartamentoId")
    MoradorCreateDTO toCreateDto(Morador entity);

    // update nunca toca em id, função, senha nem apartamento (este último é resolvido no service)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "funcao", ignore = true)
    @Mapping(target = "senha", ignore = true)
    @Mapping(target = "apartamento", ignore = true)
    void updateEntityFromDto(MoradorUpdateDTO updateDTO, @MappingTarget Morador entity);
}