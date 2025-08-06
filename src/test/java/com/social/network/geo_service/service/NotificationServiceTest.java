package com.social.network.geo_service.service;

import com.social.network.geo_service.dto.NotificationDto;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.kafka.core.KafkaTemplate;

public class NotificationServiceTest {

    @Test
    void testSendNotification() {
        KafkaTemplate<String, NotificationDto> kafkaTemplate = Mockito.mock(KafkaTemplate.class);
        NotificationService service = new NotificationService(kafkaTemplate);

        NotificationDto dto = new NotificationDto("Test Title", "Test Message");

        service.sendNotification(dto);

        Mockito.verify(kafkaTemplate).send("notificationTopic", dto);
    }
}