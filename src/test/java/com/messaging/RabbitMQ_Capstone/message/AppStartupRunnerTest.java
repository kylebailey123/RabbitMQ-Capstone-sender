package com.messaging.RabbitMQ_Capstone.message;

import com.messaging.RabbitMQ_Capstone.message.producer.Producer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class AppStartupRunnerTest {


    private Producer producer;
    private AppStartupRunner runner;

    @BeforeEach
    void setUp() {
        producer = mock(Producer.class);
        runner = new AppStartupRunner(producer);
    }

    @Test
    void shouldSendExactly200MessagesToSportsTopic() throws Exception {
        runner.run("200");

        verify(producer, times(200)).sendMessage(eq("sports"), anyString());
    }

    @Test
    void shouldSendFirstAndLastMessageWithExpectedPrefixAndCounter() throws Exception {
        runner.run("100");

        ArgumentCaptor<String> msgCaptor = ArgumentCaptor.forClass(String.class);
        verify(producer, times(100)).sendMessage(eq("sports"), msgCaptor.capture());

        String first = msgCaptor.getAllValues().getFirst();
        String last = msgCaptor.getAllValues().getLast();

        assertTrue(first.startsWith("Hello World Count:0 Random ID Number: "));
        assertTrue(last.startsWith("Hello World Count:99 Random ID Number: "));
    }
}