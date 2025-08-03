package ru.vinpin.statisticservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CallDtoToSave {

    private Long managerId;

    private String callName;

    private String name;

    private Long statusId;

    private Long postId;

    private String postName;

    private LocalDate date;

}
