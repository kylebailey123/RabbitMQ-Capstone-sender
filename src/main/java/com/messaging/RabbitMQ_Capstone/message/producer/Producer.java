package com.messaging.RabbitMQ_Capstone.message.producer;

import org.springframework.stereotype.Service;

@Service
public interface Producer {
    void sendMessage(String exchange, String routingKey, Object message);
    void sendMessage(String routingKey, Object message);
}
