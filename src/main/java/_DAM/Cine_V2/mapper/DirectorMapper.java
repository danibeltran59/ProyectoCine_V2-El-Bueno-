package _DAM.Cine_V2.mapper;

import _DAM.Cine_V2.dto.DirectorDTO;
import _DAM.Cine_V2.modelo.Director;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DirectorMapper {
    DirectorDTO toDTO(Director director);

    Director toEntity(DirectorDTO directorDTO);
}
