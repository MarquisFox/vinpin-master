package ru.vinpin.statisticservice.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class MessageDto {

    private String callName; // Имя звонка или файла
    private String competence; // Название компетенции
    private Map<String, List<IndicatorDTO>> indicator;
    private int penalty; // Штраф
    private String managerCode; // Код менеджера
}
