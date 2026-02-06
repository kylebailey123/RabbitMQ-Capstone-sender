package com.messaging.RabbitMQ_Capstone.message;

import com.messaging.RabbitMQ_Capstone.message.producer.Producer;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@AllArgsConstructor
@Slf4j
public class AppStartupRunner implements CommandLineRunner {
    @Autowired
    private Producer producer;

    @Override
    public void run(String... args) throws Exception {
       log.info("Sending 10000 messages");
        Random random = new Random();
        for(int i=0; i<10000; i++){
            String msg ="Hello World Count:"+ i + " Random ID Number: " + random.nextLong();
            if (i % 10 == 0) // Pause after every 10 message for a second
                Thread.sleep(1000);
            producer.sendMessage("sports",msg );
        }
        log.info("10000 messages sent");
    }
}
