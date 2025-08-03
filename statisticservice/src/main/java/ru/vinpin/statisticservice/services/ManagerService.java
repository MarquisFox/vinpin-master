package ru.vinpin.statisticservice.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vinpin.statisticservice.converter.ManagerConverter;
import ru.vinpin.statisticservice.dto.ManagerDto;
import ru.vinpin.statisticservice.entity.ManagerEntity;
import ru.vinpin.statisticservice.repository.ManagerRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ManagerService {
    @Autowired
    ManagerRepository managerRepository;
    @Autowired
    ManagerConverter managerConverter;

    public boolean addManager(ManagerDto dto){
        managerRepository.save(managerConverter.toEntity(dto));
        return true;
    }

    public ManagerEntity save(ManagerEntity entity){
        return managerRepository.save(entity);
    }

    public List<ManagerDto> getAllManagers(){
        return managerRepository.findAll().stream().map(managerConverter::toDto).collect(Collectors.toList());
    }

    public boolean existByCode(String code){
        return managerRepository.existsByCode(code);
    }

    public ManagerEntity findById(Long id){
        return managerRepository.findById(id).orElse(null);
    }

    public ManagerEntity findByCode(String code){
        return managerRepository.findByCode(code);
    }
}
