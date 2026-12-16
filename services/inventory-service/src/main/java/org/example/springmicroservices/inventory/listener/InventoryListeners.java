package org.example.springmicroservices.inventory.listener;

import java.nio.charset.StandardCharsets;

import lombok.extern.slf4j.Slf4j;
import org.example.springmicroservices.inventory.config.InventoryChannels;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
class InventoryListeners {

    @KafkaListener(topics = InventoryChannels.TOPIC)
    void onKafkaOrder(String json) {
        log.info("Kafka order-topic received {}", json);
    }

    @RabbitListener(queues = InventoryChannels.QUEUE)
    void onRabbitOrder(Message message) {
        log.info("RabbitMQ order-queue received {}", new String(message.getBody(), StandardCharsets.UTF_8));
    }
}
