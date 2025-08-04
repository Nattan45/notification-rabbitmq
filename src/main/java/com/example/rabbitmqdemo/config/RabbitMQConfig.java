package com.example.rabbitmqdemo.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


/**
 * RabbitMQConfig defines the queue used in this application.
 * This is where we tell Spring Boot to create a named queue
 * when the application starts.
 */
@Configuration
public class RabbitMQConfig {

    // Name of the queue that both sender and listener will use
    public static final String QUEUE = "notificationQueue";


    /**
     * This bean creates a simple (non-durable) queue in RabbitMQ.
     * If the queue does not exist, it will be created automatically.
     */
    @Bean
    public Queue queue() {
        return new Queue(QUEUE, false);  // false = non-durable (disappears if RabbitMQ restarts)
    }
}
