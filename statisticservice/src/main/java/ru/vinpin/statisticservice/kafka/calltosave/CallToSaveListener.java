package ru.vinpin.statisticservice.kafka.calltosave;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.vinpin.statisticservice.dto.CallDto;
import ru.vinpin.statisticservice.dto.CallDtoToSave;
import ru.vinpin.statisticservice.entity.ManagerEntity;
import ru.vinpin.statisticservice.services.CallService;
import ru.vinpin.statisticservice.services.ManagerService;

@Component
public class CallToSaveListener {
    @Autowired
    private CallService callService;
    @Autowired
    private ManagerService managerService;

    @KafkaListener(topics = "callTopic", groupId = "callListener", containerFactory = "callToSaveListenerContainerFactory")
    public void readTopic(CallDtoToSave str) {
        System.out.println(str);
        ManagerEntity manager;
        if(callService.existByCallName(str.getCallName())){
            return;
        }
        if(managerService.existByCode(String.valueOf(str.getManagerId()))){
            manager = managerService.findByCode(String.valueOf(str.getManagerId()));
        }
        else{
            manager = new ManagerEntity();
            manager.setCode(String.valueOf(str.getManagerId()));
            manager.setName(str.getName());
            manager = managerService.save(manager);
        }
        CallDto callDto = new CallDto();
        callDto.setDate(str.getDate());
        callDto.setStatusId(str.getStatusId());
        callDto.setDate(str.getDate());
        callDto.setManagerId(str.getManagerId());
        callDto.setCallName(str.getCallName());
        callDto.setManagerId(manager.getId());
        callService.addCall(callDto);
    }
}
