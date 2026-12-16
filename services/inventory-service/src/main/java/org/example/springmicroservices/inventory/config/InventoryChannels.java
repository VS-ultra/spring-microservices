package org.example.springmicroservices.inventory.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class InventoryChannels {

    public static final String TOPIC = "order-topic";
    public static final String QUEUE = "order-queue";

    @Bean
    Queue orderQueue() {
        return new Queue(QUEUE, true);
    }
}
