package com.example.rabbitmqdemo.service;

import com.example.rabbitmqdemo.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;


/**
 * MessageListener listens for incoming messages from RabbitMQ.
 * Whenever a message is received on the queue, this method is triggered.
 */
@Service
public class MessageListener {



    /**
     * This method will be called automatically when a message is received on the queue.
     * Spring uses @RabbitListener to listen to the named queue.
     */
    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveMessage(String message) {
        System.out.println("📩 Received Message: " + message);
    }
}
