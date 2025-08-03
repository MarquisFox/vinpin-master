package ru.vinpin.bitrixadapterservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BitrixCall {
    @JsonProperty("RECORD_NAME")
    private String recordName;
    
    @JsonProperty("DATE_CREATE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDate dateCreated;

    @JsonProperty("MANAGER")
    private Manager manager;
}