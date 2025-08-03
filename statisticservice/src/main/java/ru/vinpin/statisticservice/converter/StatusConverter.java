package ru.vinpin.statisticservice.converter;

import org.mapstruct.Mapper;
import ru.vinpin.statisticservice.dto.StatusDto;
import ru.vinpin.statisticservice.entity.StatusEntity;

@Mapper(componentModel = "spring")
public interface StatusConverter {
    StatusDto toDto(StatusEntity entity);

    StatusEntity toEntity(StatusDto dto);
}
