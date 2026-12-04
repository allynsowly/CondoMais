package br.com.condomais.reserva.mapper;

import br.com.condomais.reserva.DTOs.ReservaCreateDTO;
import br.com.condomais.reserva.DTOs.ReservaResponseDTO;
import br.com.condomais.reserva.DTOs.ReservaUpdateDTO;
import br.com.condomais.reserva.model.Reserva;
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
public interface ReservaMapper {

    // areaComum e morador são resolvidos no service; status inicial também
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "areaComum", ignore = true)
    @Mapping(target = "morador", ignore = true)
    @Mapping(target = "status", ignore = true)
    Reserva toEntity(ReservaCreateDTO createDTO);

    ReservaResponseDTO toResponseDto(Reserva entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "areaComum", ignore = true)
    @Mapping(target = "morador", ignore = true)
    void updateEntityFromDto(ReservaUpdateDTO updateDTO, @MappingTarget Reserva entity);
}