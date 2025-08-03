package ru.vinpin.statisticservice.kafka.tonalitylistener;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import ru.vinpin.statisticservice.dto.TonalityMessage;
import ru.vinpin.statisticservice.dto.TonalityMessage;

import java.util.HashMap;
import java.util.Map;

@EnableKafka
@Configuration
public class TonalityListenerConfig {
    @Bean
    public DefaultKafkaConsumerFactory<String, TonalityMessage> tonalityConsumerFactory(){
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        configProps.put(ConsumerConfig.GROUP_ID_CONFIG, "tonality_group");

        JsonDeserializer<TonalityMessage> deserializer = new JsonDeserializer<>(TonalityMessage.class);
        deserializer.setRemoveTypeHeaders(true);
        deserializer.addTrustedPackages("*");

        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), deserializer);
    }
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, TonalityMessage> groupsTonalityListenerContainerFactory(){
        var factory = new ConcurrentKafkaListenerContainerFactory<String, TonalityMessage>();
        factory.setConsumerFactory(tonalityConsumerFactory());
        factory.getContainerProperties().setPollTimeout(1000);
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);
        return factory;
    }
}
