package com.messaging.RabbitMQ_Capstone.message.producer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static org.mockito.Mockito.verify;
class MessageProducerTest {

    private RabbitTemplate rabbitTemplate;
    private MessageProducer messageProducer;

    @BeforeEach void setUp() {
        rabbitTemplate = Mockito.mock(RabbitTemplate.class);
        messageProducer = new MessageProducer(rabbitTemplate);
    }

    @Test void sendMessage_withExchangeAndRoutingKey_shouldCallConvertAndSend() {
        String exchange = "ex.test";
        String routingKey = "sports";
        String payload = "hello";

        messageProducer.sendMessage(exchange, routingKey, payload);

        verify(rabbitTemplate).convertAndSend(exchange, routingKey, payload);
    }

    @Test void sendMessage_withRoutingKeyOnly_shouldUseDefaultExchange() {
        String routingKey = "sports";
        String payload = "hello";

        messageProducer.sendMessage(routingKey, payload);

        verify(rabbitTemplate).convertAndSend("ex.messages.1", routingKey, payload);
    }
}