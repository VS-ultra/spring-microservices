package org.example.springmicroservices.order.service;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;

import lombok.RequiredArgsConstructor;
import org.example.springmicroservices.order.config.OrderChannels;
import org.example.springmicroservices.order.dto.OrderDto;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class OrderPublisher {

    private final KafkaTemplate<String, String> kafka;
    private final RabbitTemplate rabbit;
    private final ObjectMapper objectMapper;
    private final ExecutorService orderPublishExecutor;

    public CompletableFuture<Void> publish(OrderDto order) {
        String json = objectMapper.writeValueAsString(order);
        CompletableFuture<?> kafkaResult = sendAsync(() -> kafka.send(OrderChannels.TOPIC, order.orderId(), json));
        CompletableFuture<?> rabbitResult = sendAsync(() -> publishToRabbit(json));
        return CompletableFuture.allOf(kafkaResult, rabbitResult).orTimeout(12, TimeUnit.SECONDS);
    }

    private CompletableFuture<Void> publishToRabbit(String json) {
        MessageProperties properties = new MessageProperties();
        properties.setContentType(MessageProperties.CONTENT_TYPE_JSON);
        properties.setContentEncoding(StandardCharsets.UTF_8.name());
        properties.setDeliveryMode(MessageDeliveryMode.PERSISTENT);
        CorrelationData correlation = new CorrelationData();

        rabbit.send("", OrderChannels.QUEUE, new Message(json.getBytes(StandardCharsets.UTF_8), properties), correlation);
        return correlation.getFuture().thenAccept(confirm -> {
            if (!confirm.ack() || correlation.getReturned() != null) {
                throw new IllegalStateException("RabbitMQ did not confirm delivery to order-queue");
            }
        });
    }

    private <T> CompletableFuture<T> sendAsync(Supplier<CompletableFuture<T>> send) {
        return CompletableFuture.supplyAsync(send, orderPublishExecutor).thenCompose(Function.identity());
    }
}
