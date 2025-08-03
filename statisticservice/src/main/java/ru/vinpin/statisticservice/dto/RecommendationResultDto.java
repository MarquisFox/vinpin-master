package ru.vinpin.statisticservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
public class RecommendationResultDto {

    @JsonProperty("callName")
    private String callName;

    @JsonProperty("completed")
    private Map<String, Boolean> completed;

    @JsonProperty("notCompleted")
    private Map<String, Boolean> notCompleted;

    @JsonProperty("penaltyPoints")
    private Map<String, Integer> penaltyPoints;

    @JsonProperty("recommendations")
    private Map<String, String> recommendations;
}