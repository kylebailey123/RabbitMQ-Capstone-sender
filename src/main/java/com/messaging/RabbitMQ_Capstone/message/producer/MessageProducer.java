package com.messaging.RabbitMQ_Capstone.message.producer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageProducer implements Producer {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public MessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(String exchange, String routingKey, Object message) {
        System.out.println("Sending message: {}" + message);
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
    }

    public void sendMessage(String routingKey, Object message) {
        sendMessage("ex.messages.1",routingKey, message);
    }
}