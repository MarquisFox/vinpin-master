package ru.vinpin.statisticservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ManagerAndCallsDto {
    private Long id;
    private String name;
    private List<CallDto> calls;
}