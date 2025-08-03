package ru.vinpin.statisticservice.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.BeanUtils;
import ru.vinpin.statisticservice.dto.CallDto;
import ru.vinpin.statisticservice.entity.CallEntity;
import ru.vinpin.statisticservice.entity.ManagerEntity;
import ru.vinpin.statisticservice.entity.StatusEntity;
import ru.vinpin.statisticservice.entity.TonalityEntity;

@Mapper(componentModel = "spring", uses = {RecommendationResultMapper.class})
public interface CallConverter {

    @Mapping(source = "manager.id", target = "managerId")
    @Mapping(source = "status.id", target = "statusId")
    @Mapping(source = "tonality.id", target = "tonalityId")
    CallDto toDto(CallEntity entity);

    @Mapping(target = "manager", source = "managerId", qualifiedByName = "mapManager")
    @Mapping(target = "status", source = "statusId", qualifiedByName = "mapStatus")
    @Mapping(target = "tonality", source = "tonalityId", qualifiedByName = "mapTonality")
    CallEntity toEntity(CallDto dto);

    // Кастомные методы маппинга
    @Named("mapManager")
    default ManagerEntity mapManager(Long managerId) {
        if (managerId == null) return null;
        ManagerEntity manager = new ManagerEntity();
        manager.setId(managerId);
        return manager;
    }

    @Named("mapStatus")
    default StatusEntity mapStatus(Long statusId) {
        if (statusId == null) return null;
        StatusEntity status = new StatusEntity();
        status.setId(statusId);
        return status;
    }

    @Named("mapTonality")
    default TonalityEntity mapTonality(Long tonalityId) {
        if (tonalityId == null) return null;
        TonalityEntity tonality = new TonalityEntity();
        tonality.setId(tonalityId);
        return tonality;
    }
}