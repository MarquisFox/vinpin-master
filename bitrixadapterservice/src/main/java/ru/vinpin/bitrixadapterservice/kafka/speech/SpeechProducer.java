package ru.vinpin.bitrixadapterservice.kafka.speech;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.vinpin.bitrixadapterservice.dto.ReadingDto;

@Component
public class SpeechProducer {
    @Autowired
    private KafkaTemplate<String, ReadingDto> producer;

    public void sendMessage(ReadingDto message) {
        producer.send("speechTopic", message);
    }
}
