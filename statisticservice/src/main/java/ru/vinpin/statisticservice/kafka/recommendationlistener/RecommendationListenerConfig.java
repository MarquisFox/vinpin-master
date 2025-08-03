package ru.vinpin.statisticservice.kafka.recommendationlistener;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import ru.vinpin.statisticservice.dto.RecommendationResultDto;

import java.util.HashMap;
import java.util.Map;

@EnableKafka
@Configuration
public class RecommendationListenerConfig {
    @Bean
    public DefaultKafkaConsumerFactory<String, RecommendationResultDto> recommendationConsumerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        configProps.put(ConsumerConfig.GROUP_ID_CONFIG, "recommendation_group");

        JsonDeserializer<RecommendationResultDto> deserializer = new JsonDeserializer<>(RecommendationResultDto.class);
        deserializer.setRemoveTypeHeaders(true);
        deserializer.addTrustedPackages("*");

        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), deserializer);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, RecommendationResultDto> groupsRecommendationListenerContainerFactory() {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, RecommendationResultDto>();
        factory.setConsumerFactory(recommendationConsumerFactory());
        factory.getContainerProperties().setPollTimeout(1000);
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);
        return factory;
    }
}
