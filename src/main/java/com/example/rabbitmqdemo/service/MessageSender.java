package com.example.rabbitmqdemo.service;

import com.example.rabbitmqdemo.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;


/**
 * MessageSender is responsible for sending messages to RabbitMQ.
 * It uses RabbitTemplate, which is Spring’s helper for AMQP messaging.
 */
@Service
public class MessageSender {

    private final RabbitTemplate rabbitTemplate;

    // Constructor injection for RabbitTemplate
    public MessageSender(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }


    /**
     * Sends a text message to the configured queue.
     * The message will be delivered to any listener subscribed to this queue.
     */
    public void sendMessage(String message) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE, message);
    }
}
