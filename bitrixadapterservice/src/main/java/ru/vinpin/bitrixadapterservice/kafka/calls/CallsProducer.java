package ru.vinpin.bitrixadapterservice.kafka.calls;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.vinpin.bitrixadapterservice.dto.CallDtoToSave;

@Component
public class CallsProducer {
    @Autowired
    private KafkaTemplate<String, CallDtoToSave> producer;

    public void sendMessage(CallDtoToSave message) {
        producer.send("callTopic", message);
    }
}
