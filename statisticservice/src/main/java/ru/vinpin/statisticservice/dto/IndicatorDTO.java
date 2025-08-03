package ru.vinpin.statisticservice.dto;

import lombok.Data;

@Data
class IndicatorDTO {
    private String indicatorName; // Название индикатора
    private int penalty; // Штраф
    private String reason; // Синоним
}