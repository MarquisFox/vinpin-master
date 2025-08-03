package ru.vinpin.statisticservice.kafka.tonalitylistener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.vinpin.statisticservice.dto.MessageDto;
import ru.vinpin.statisticservice.dto.TonalityMessage;
import ru.vinpin.statisticservice.entity.CallEntity;
import ru.vinpin.statisticservice.repository.TonalityRepository;
import ru.vinpin.statisticservice.services.CallService;

@Component
public class TonalityListener {
    @Autowired
    private CallService callService;
    @Autowired
    private TonalityRepository tonalityRepository;

    @KafkaListener(topics = "tonalityTopic", groupId = "1", containerFactory = "groupsTonalityListenerContainerFactory")
    public void readTopic(TonalityMessage str){
        CallEntity callEntity = callService.findCallByCallName(str.getCallName());
        if (callEntity == null) {
            return;
        }
        callEntity.setTonality(tonalityRepository.findByCodeIgnoreCase(str.getTonality()));
        callService.save(callEntity);
        System.out.println(str);
    }
}
