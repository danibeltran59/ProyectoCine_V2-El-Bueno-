package _DAM.Cine_V2.mapper;

import _DAM.Cine_V2.dto.ActorDTO;
import _DAM.Cine_V2.modelo.Actor;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ActorMapper {
    ActorDTO toDTO(Actor actor);

    Actor toEntity(ActorDTO actorDTO);
}
