package com.social.network.geo_service.service;

import com.social.network.geo_service.dto.NotificationDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final KafkaTemplate<String, NotificationDto> kafkaTemplate;

    public NotificationService(KafkaTemplate<String, NotificationDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendNotification(NotificationDto notification) {
        kafkaTemplate.send("notificationTopic", notification);
    }
}
