package ru.vinpin.statisticservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CallDto {
    private Long id;

    private Long managerId;

    private Long statusId;

    private Long tonalityId;

    private RecommendationResultDto recommendationResultDto;

    private Integer penaltyPoints;

    private LocalDate date;

    private Duration duration;

    private String callName;
}
