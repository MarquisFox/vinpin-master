package ru.vinpin.statisticservice.dto;

import lombok.Data;

@Data
public class IndicatorItem {
    private String description;
    private int value;
    private String entity;
}
