package _DAM.Cine_V2.mapper;

import _DAM.Cine_V2.dto.SalaDTO;
import _DAM.Cine_V2.modelo.Sala;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SalaMapper {
    SalaDTO toDTO(Sala sala);

    Sala toEntity(SalaDTO salaDTO);
}
