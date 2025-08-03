package ru.vinpin.statisticservice.services.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import ru.vinpin.statisticservice.dto.CallDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Component
public class CallValidator {

    public void validateManagerIds(List<Long> managerIds) {
        if (CollectionUtils.isEmpty(managerIds)) {
            throw new IllegalArgumentException("Manager IDs cannot be null or empty.");
        }
    }

    public void validateStatusIds(List<Long> statusIds) {
        if (CollectionUtils.isEmpty(statusIds)) {
            throw new IllegalArgumentException("Status IDs cannot be null or empty.");
        }
    }
    @Value("${call.data.retention.years}")
    private int dataRetentionYears;
    public void validateDates(LocalDate startDate, LocalDate endDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Start date cannot be null.");
        }
        if (endDate == null) {
            throw new IllegalArgumentException("End date cannot be null.");
        }

        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before or equal to end date.");
        }

        if (endDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("End date cannot be in the future.");
        }

        if (startDate.isBefore(LocalDate.now().minusYears(dataRetentionYears))) {
            throw new IllegalArgumentException("Start date cannot be older than " + dataRetentionYears + " years.");
        }
    }

    public void validateCallEntity(CallDto call) {
        if (call == null) {
            throw new IllegalArgumentException("Call entity cannot be null.");
        }
    }
}
