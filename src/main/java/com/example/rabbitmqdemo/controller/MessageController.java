package com.example.rabbitmqdemo.controller;

import com.example.rabbitmqdemo.service.MessageSender;
import org.springframework.web.bind.annotation.*;


/**
 * MessageController exposes a REST API endpoint to trigger message sending.
 * This simulates a client request that puts a message on the queue.
 */
@RestController
@RequestMapping("/api/notifications")
public class MessageController {

    private final MessageSender sender;


    // Inject MessageSender so we can send messages through the API
    public MessageController(MessageSender sender) {
        this.sender = sender;
    }


    /**
     * This endpoint sends a message to RabbitMQ when accessed.
     * Example: GET /api/notifications/send?message=Hello
     */
    @GetMapping("/send")
    public String send(@RequestParam String message) {
        sender.sendMessage(message);  // Send the message to the queue
        return "✅ Message sent: " + message;
    }
}
