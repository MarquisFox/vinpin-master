package ru.vinpin.statisticservice.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.BeanUtils;
import ru.vinpin.statisticservice.dto.ManagerDto;
import ru.vinpin.statisticservice.entity.ManagerEntity;

@Mapper(componentModel = "spring")
public interface ManagerConverter {

    ManagerDto toDto(ManagerEntity entity);

    ManagerEntity toEntity(ManagerDto dto);
}

