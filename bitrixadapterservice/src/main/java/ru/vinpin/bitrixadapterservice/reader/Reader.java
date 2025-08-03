package ru.vinpin.bitrixadapterservice.reader;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.vinpin.bitrixadapterservice.dto.CallDtoToSave;
import ru.vinpin.bitrixadapterservice.dto.ManagerDto;
import ru.vinpin.bitrixadapterservice.dto.ReadingDto;
import ru.vinpin.bitrixadapterservice.kafka.calls.CallsProducer;
import ru.vinpin.bitrixadapterservice.kafka.speech.SpeechProducer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Random;


@EnableScheduling
@Component
public class Reader {
    @Autowired
    private SpeechProducer speechProducer;
    @Autowired
    private CallsProducer callsProducer;

    private Random random = new Random();
    private List<ReadingDto> readings;

    private List<ManagerDto> managers;


    public Reader() {
        loadReadings();
        loadManagers();
    }

    private void loadReadings() {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("json/data.json");
            if (inputStream == null) {
                throw new FileNotFoundException();
            }
            readings = objectMapper.readValue(inputStream, new TypeReference<List<ReadingDto>>() {
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadManagers() {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("json/managerData.json");
            if (inputStream == null) {
                throw new FileNotFoundException();
            }
            managers = objectMapper.readValue(inputStream, new TypeReference<List<ManagerDto>>() {
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Scheduled(fixedRate = 600)
    public void sendRandomMessage() {
        System.out.println("запуск шидулера");
        ReadingDto readingDto = readings.get(random.nextInt(readings.size()-1));
        long managerId = Long.parseLong(readingDto.getManagerId());
//        readingDto.setCallName("2025-03-11__10-58-08.mp3");
        speechProducer.sendMessage(readingDto);
        ManagerDto managerDto = managers.get((int) managerId);
        CallDtoToSave callDtoToSave = new CallDtoToSave();
        callDtoToSave.setManagerId(managerId);
        callDtoToSave.setCallName(readingDto.getCallName());
        callDtoToSave.setDate(readingDto.getDate());
        callDtoToSave.setPostId(managerDto.getPostId());
        callDtoToSave.setName(managerDto.getName());
        callDtoToSave.setStatusId(0L);
        callsProducer.sendMessage(callDtoToSave);
    }
}
