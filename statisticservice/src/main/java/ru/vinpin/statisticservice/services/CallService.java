package ru.vinpin.statisticservice.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vinpin.statisticservice.converter.CallConverter;
import ru.vinpin.statisticservice.dto.CallDto;
import ru.vinpin.statisticservice.entity.CallEntity;
import ru.vinpin.statisticservice.repository.CallRepository;
import ru.vinpin.statisticservice.services.utils.CallValidator;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CallService {

    @Autowired
    private CallRepository callRepository;
    @Autowired
    private CallValidator callValidator;
    @Autowired
    private CallConverter callConverter;

    public CallEntity addCall(CallDto call) {
        callValidator.validateCallEntity(call);
        CallEntity callEntity = callConverter.toEntity(call);
        if (callEntity.getDuration() == null) {
            callEntity.setDuration(Duration.ZERO);
        }
        return callRepository.save(callEntity);
    }

    public void save(CallEntity call) {
        callRepository.save(call);
    }

    public List<CallDto> getCallsByStatuses(List<Long> statusIds) {
        callValidator.validateStatusIds(statusIds);
        return callRepository.findAllByStatusIn(statusIds).stream().map(callConverter::toDto).collect(Collectors.toList());
    }

    public List<CallDto> getCallsByPeriodAndStatuses(LocalDate startDate, LocalDate endDate, List<Long> statusIds) {
        callValidator.validateDates(startDate, endDate);
        callValidator.validateStatusIds(statusIds);
        return callRepository.findAllByDateAndStatusIn(startDate, endDate, statusIds).stream().map(callConverter::toDto).collect(Collectors.toList());
    }

    public List<CallDto> getCallsByManagers(List<Long> managerIds) {
        callValidator.validateManagerIds(managerIds);
        return callRepository.findAllByManagerIn(managerIds).stream().map(callConverter::toDto).collect(Collectors.toList());
    }

    public List<CallEntity> getCallsByPeriod(LocalDate startDate, LocalDate endDate) {
        callValidator.validateDates(startDate, endDate);
        return callRepository.findAllByDate(startDate, endDate);
    }

    public List<CallDto> getCallsByManagersAndPeriod(List<Long> managerIds, LocalDate startDate, LocalDate endDate) {
        callValidator.validateDates(startDate, endDate);
        callValidator.validateManagerIds(managerIds);
        return callRepository.findAllByManagerInAndDate(managerIds, startDate, endDate).stream().map(callConverter::toDto).collect(Collectors.toList());
    }

    public List<CallDto> getCallsByManagersAndPeriodAndStatuses(List<Long> managerIds, LocalDate startDate, LocalDate endDate, List<Long> statusIds) {
        callValidator.validateDates(startDate, endDate);
        callValidator.validateStatusIds(statusIds);
        callValidator.validateManagerIds(managerIds);
        return callRepository.findAllByManagerInAndDateAndStatusIn(managerIds, startDate, endDate, statusIds).stream().map(callConverter::toDto).collect(Collectors.toList());
    }

    public List<CallEntity> getAllCalls() {

        return callRepository.findAll();
    }

    public CallDto getCallById(Long id) {
        if (id == 0) {
            throw new IllegalArgumentException("Id cannot be null");
        }
        return callConverter.toDto(callRepository.findById(id).get());
    }

    public CallEntity findCallByCallName(String callName){
        return callRepository.findByCallNameIgnoreCase(callName);
    }

    public boolean existByCallName(String callName){
        return callRepository.existsByCallNameIgnoreCase(callName);
    }
}
