package ru.vinpin.statisticservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.vinpin.statisticservice.dto.ManagerDto;
import ru.vinpin.statisticservice.services.ManagerService;

import java.util.List;

@RestController
@RequestMapping("/manager")
@CrossOrigin(origins = "http://localhost:3000")
public class MangerController {
    @Autowired
    private ManagerService managerService;

    @GetMapping("/get-all-managers")
    public List<ManagerDto> getAllManagers() {
        return managerService.getAllManagers();
    }

    @PostMapping("/add-manager")
    public boolean addManagers(@RequestBody ManagerDto dto) {
        return managerService.addManager(dto);
    }
}
