package org.example.springmicroservices.order.config;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration(proxyBeanMethods = false)
public class OrderChannels {

    public static final String TOPIC = "order-topic";
    public static final String QUEUE = "order-queue";

    @Bean
    NewTopic orderTopic() {
        return TopicBuilder.name(TOPIC).partitions(1).replicas(1).build();
    }

    @Bean
    Queue orderQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean(destroyMethod = "close")
    ExecutorService orderPublishExecutor() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }
}
