package ru.vinpin.statisticservice.converter;

import com.google.gson.Gson;
import org.springframework.stereotype.Component;
import ru.vinpin.statisticservice.dto.RecommendationResultDto;

@Component
public class RecommendationResultMapper {
    
    public String toString(RecommendationResultDto dto) {
        if (dto == null) return null;
        // Пример сериализации в JSON
        return new Gson().toJson(dto);
    }
    
    public RecommendationResultDto fromString(String json) {
        if (json == null) return null;
        // Пример десериализации из JSON
        return new Gson().fromJson(json, RecommendationResultDto.class);
    }
}