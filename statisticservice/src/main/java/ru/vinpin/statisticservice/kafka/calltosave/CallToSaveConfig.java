package ru.vinpin.statisticservice.kafka.calltosave;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import ru.vinpin.statisticservice.dto.CallDtoToSave;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CallToSaveConfig {
    @Bean
    public DefaultKafkaConsumerFactory<String, CallDtoToSave> callToSaveConsumerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        configProps.put(ConsumerConfig.GROUP_ID_CONFIG, "call_group");
        CustomJsonDeserializer<CallDtoToSave> deserializer = new CustomJsonDeserializer<>(CallDtoToSave.class);
        deserializer.ignoreTypeHeaders();
        deserializer.addTrustedPackages("*");
        deserializer.setRemoveTypeHeaders(false);
        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), deserializer);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, CallDtoToSave> callToSaveListenerContainerFactory() {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, CallDtoToSave>();
        factory.setConsumerFactory(callToSaveConsumerFactory());
        factory.getContainerProperties().setPollTimeout(1000);
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);
        return factory;
    }
}
