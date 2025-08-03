package ru.vinpin.statisticservice.kafka.recommendationlistener;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.vinpin.statisticservice.dto.RecommendationResultDto;
import ru.vinpin.statisticservice.entity.CallEntity;
import ru.vinpin.statisticservice.entity.StatusEntity;
import ru.vinpin.statisticservice.repository.StatusRepository;
import ru.vinpin.statisticservice.services.CallService;

@Component
public class RecommendationListener {
    @Autowired
    private CallService callService;
    @Autowired
    private StatusRepository statusRepository;

    @KafkaListener(topics = "recommendationTopic", groupId = "1", containerFactory = "groupsRecommendationListenerContainerFactory")
    public void readTopic(RecommendationResultDto str) {
        CallEntity callEntity = callService.findCallByCallName(str.getCallName());
        if (callEntity == null) {
            return;
        }
        StatusEntity statusEntity;
        String statusCode;
        if (callEntity.getStatus()!= null && "2".equals(callEntity.getStatus().getCode())) {
            statusCode = "4";
        } else {
            statusCode = "3";
        }
        statusEntity = statusRepository.findByCode(statusCode);
        callEntity.setStatus(statusEntity);
        callEntity.setRecommendationResult(new Gson().toJson(str));
        callService.save(callEntity);
        System.out.println(str);
    }
}
