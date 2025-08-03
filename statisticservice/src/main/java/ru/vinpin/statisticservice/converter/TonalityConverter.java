package ru.vinpin.statisticservice.converter;

import org.mapstruct.Mapper;
import ru.vinpin.statisticservice.dto.TonalityDto;
import ru.vinpin.statisticservice.entity.TonalityEntity;

@Mapper(componentModel = "spring")
public interface TonalityConverter {
    TonalityDto toDto(TonalityEntity entity);

    TonalityEntity toEntity(TonalityDto dto);
}
