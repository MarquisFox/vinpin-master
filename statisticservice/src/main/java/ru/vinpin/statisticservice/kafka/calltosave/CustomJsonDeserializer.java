package ru.vinpin.statisticservice.kafka.calltosave;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Deserializer;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import ru.vinpin.statisticservice.dto.CallDtoToSave;

import java.util.Map;

public class CustomJsonDeserializer<T> extends JsonDeserializer<T> {
    
    public CustomJsonDeserializer(Class<T> targetType) {
        super(targetType);
    }

    @Override
    public T deserialize(String topic, byte[] data) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            // Преобразуем данные в нужный объект
            T deserialized = super.deserialize(topic, data);
            
            if (deserialized instanceof CallDtoToSave) {
                // Преобразуем в объект другого класса, если необходимо
                CallDtoToSave callDto = (CallDtoToSave) deserialized;
                // Здесь вы можете добавить логику преобразования данных
                // например, если вы хотите изменить какие-то поля перед сериализацией.
            }

            return deserialized;
        } catch (Exception e) {
            // Логируем ошибку десериализации и игнорируем её
            System.out.println("Ошибка десериализации");
            System.out.println(e);
            return null; // или можно вернуть null, если хотите игнорировать ошибку
        }
    }
}
