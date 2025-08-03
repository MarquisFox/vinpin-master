package ru.vinpin.bitrixadapterservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReadingDto {
    private String managerId;
    private LocalDate date;
    private String callName;
}
