package ru.vinpin.statisticservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.vinpin.statisticservice.converter.CallConverter;
import ru.vinpin.statisticservice.converter.RecommendationResultMapper;
import ru.vinpin.statisticservice.dto.CallDto;
import ru.vinpin.statisticservice.dto.ManagerAndCallsDto;
import ru.vinpin.statisticservice.entity.CallEntity;
import ru.vinpin.statisticservice.entity.ManagerEntity;
import ru.vinpin.statisticservice.repository.CallRepository;
import ru.vinpin.statisticservice.repository.ManagerRepository;
import ru.vinpin.statisticservice.services.CallService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/call")
@CrossOrigin(origins = "http://localhost:3000")
public class CallController {
    @Autowired
    private CallService callService;
    @Autowired
    private CallConverter callConverter;
    @Autowired
    private ManagerRepository managerRepository;
    @Autowired
    private CallRepository callRepository;

    @Autowired
    private RecommendationResultMapper recommendationResultMapper;

    @GetMapping("/get-call-by-id")
    public CallDto getCallById(@RequestParam Long id) {
        return callService.getCallById(id);
    }

    @GetMapping("/get-all-calls")
    public List<CallEntity> getAllCalls() {
        return callService.getAllCalls();
    }

    @GetMapping("/get-calls-by-statuses")
    public List<CallDto> getCallsByStatuses(@RequestParam List<Long> statusIds) {
        return callService.getCallsByStatuses(statusIds);
    }

    @GetMapping("/get-calls-by-period-and-statuses")
    public List<CallDto> getCallsByPeriodAndStatuses(@RequestParam LocalDate startDate,
                                                     @RequestParam LocalDate endDate,
                                                     @RequestParam List<Long> statusIds) {
        return callService.getCallsByPeriodAndStatuses(startDate, endDate, statusIds);
    }

    @GetMapping("/get-calls-by-managers")
    public List<CallDto> getCallsByManagers(@RequestParam List<Long> managerIds) {
        return callService.getCallsByManagers(managerIds);
    }

    @GetMapping("/get-calls-by-period")
    public List<CallDto> getCallsByPeriod(@RequestParam LocalDate startDate,
                                          @RequestParam LocalDate endDate) {
        return callService.getCallsByPeriod(startDate, endDate).stream().map(callConverter::toDto).collect(Collectors.toList());
    }

    @GetMapping("/get-tonality-by-period")
    public Map<LocalDate, List<String>> getTonalityByPeriod(@RequestParam LocalDate startDate,
                                                            @RequestParam LocalDate endDate) {
        return callService.getCallsByPeriod(startDate, endDate).stream()
                .collect(Collectors.groupingBy(
                        CallEntity::getDate,
                        Collectors.mapping(call -> call.getTonality().getCode(), Collectors.toList())
                ));
    }

    @GetMapping("/getPositiveTonalityByPeriod")
    public Map<LocalDate, Long> getPositiveTonalityByPeriod(@RequestParam LocalDate startDate,
                                                            @RequestParam LocalDate endDate) {
        return callService.getCallsByPeriod(startDate, endDate).stream()
                .filter(call -> "POSITIVE".equalsIgnoreCase(call.getTonality().getCode()))
                .collect(Collectors.groupingBy(
                        CallEntity::getDate,
                        Collectors.counting() // Считаем количество
                ));
    }

    @GetMapping("/getNeutralTonalityByPeriod")
    public Map<LocalDate, Long> getNeutralTonalityByPeriod(@RequestParam LocalDate startDate,
                                                           @RequestParam LocalDate endDate) {
        return callService.getCallsByPeriod(startDate, endDate).stream()
                .filter(call -> "NEUTRAL".equalsIgnoreCase(call.getTonality().getCode()))
                .collect(Collectors.groupingBy(
                        CallEntity::getDate,
                        Collectors.counting() // Считаем количество
                ));
    }

    @GetMapping("/getNegativeTonalityByPeriod")
    public Map<LocalDate, Long> getNegativeTonalityByPeriod(@RequestParam LocalDate startDate,
                                                            @RequestParam LocalDate endDate) {
        return callService.getCallsByPeriod(startDate, endDate).stream()
                .filter(call -> "NEGATIVE".equalsIgnoreCase(call.getTonality().getCode()))
                .collect(Collectors.groupingBy(
                        CallEntity::getDate,
                        Collectors.counting() // Считаем количество
                ));
    }

    @GetMapping("/getTonalityCountByPeriod")
    public Map<LocalDate, Long> getTonalityCountByPeriod(@RequestParam LocalDate startDate,
                                                            @RequestParam LocalDate endDate) {
        return callService.getCallsByPeriod(startDate, endDate).stream()
                .collect(Collectors.groupingBy(
                        CallEntity::getDate,
                        Collectors.counting() // Считаем количество
                ));
    }

    @GetMapping("/getCallsByManagersAndPeriod")
    public List<CallDto> getCallsByManagersAndPeriod(@RequestParam List<Long> managerIds,
                                                     @RequestParam LocalDate startDate,
                                                     @RequestParam LocalDate endDate) {
        return callService.getCallsByManagersAndPeriod(managerIds, startDate, endDate);
    }

    @GetMapping("/getCallsByManagersAndPeriodAndStatuses")
    public List<CallDto> getCallsByManagersAndPeriodAndStatuses(@RequestParam List<Long> managerIds,
                                                                @RequestParam LocalDate startDate,
                                                                @RequestParam LocalDate endDate,
                                                                @RequestParam List<Long> statusIds) {
        return callService.getCallsByManagersAndPeriodAndStatuses(managerIds, startDate, endDate, statusIds);
    }

    @GetMapping("/getAllManagersWithCalls")
    public List<ManagerAndCallsDto> getAllManagersWithCalls() {
        List<ManagerEntity> managers = managerRepository.findAll();
        List<CallEntity> calls = callRepository.findAll();

        // Группируем звонки по ID менеджера
        Map<Long, List<CallEntity>> managerCalls = calls.stream()
                .collect(Collectors.groupingBy(call -> call.getManager().getId()));

        return managerCalls.entrySet().stream()
                .map(entry -> new ManagerAndCallsDto(
                        entry.getKey(),
                        entry.getValue().get(0).getManager().getName(),
                        entry.getValue().stream()
                                .map(call -> {
                                    CallDto dto = callConverter.toDto(call);
                                    calls.stream()
                                            .filter(callEntity -> callEntity.getCallName().equals(dto.getCallName()))
                                            .findFirst()
                                            .ifPresent(callEntity -> dto.setRecommendationResultDto(
                                                    recommendationResultMapper.fromString(callEntity.getRecommendationResult())
                                            ));
                                    return dto;
                                })
                                .collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
    }

}

